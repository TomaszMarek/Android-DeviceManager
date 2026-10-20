package com.example.projekt2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity implements ElementListAdapter.OnItemClickListener {
    private ElementViewModel mElementViewModel;
    public static final int NEW_ELEMENT_ACTIVITY_REQUEST_CODE = 1;
    public static final int EDIT_ELEMENT_ACTIVITY_REQUEST_CODE = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button deleteAllButton = findViewById(R.id.delete_all_button);
        deleteAllButton.setOnClickListener(view -> mElementViewModel.deleteAll());

        final ElementListAdapter adapter = new ElementListAdapter(this);
        adapter.setOnItemClickListener(this);
        RecyclerView recyclerView = findViewById(R.id.recyclerview);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        mElementViewModel = new ViewModelProvider(this).get(ElementViewModel.class);
        mElementViewModel.getAllElements().observe(this, adapter::setElements);

        FloatingActionButton fab = findViewById(R.id.fabMain);
        fab.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, AddElementActivity.class);
            startActivityForResult(intent, NEW_ELEMENT_ACTIVITY_REQUEST_CODE);
        });

        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    Element element = adapter.getElementAtPosition(position);
                    mElementViewModel.delete(element);
                }
            }
        });
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    @Override
    public void onItemClick(Element element) {
        Intent intent = new Intent(MainActivity.this, AddElementActivity.class);
        intent.putExtra(AddElementActivity.EXTRA_ID, element.getId());
        intent.putExtra(AddElementActivity.EXTRA_MANUFACTURER, element.getManufacturer());
        intent.putExtra(AddElementActivity.EXTRA_MODEL, element.getModel());
        intent.putExtra(AddElementActivity.EXTRA_ANDROID_VERSION, element.getAndroidVersion());
        intent.putExtra(AddElementActivity.EXTRA_WWW, element.getWww());
        startActivityForResult(intent, EDIT_ELEMENT_ACTIVITY_REQUEST_CODE);
    }

    @Override
    public void onActivityResult(int kodZadania, int kodZakonczenia, Intent data) {
        super.onActivityResult(kodZadania, kodZakonczenia, data);

        // Zabezpieczenie przed crashem: dane przetwarzamy wyłącznie przy poprawnym zapisie
        if (kodZakonczenia == RESULT_OK && data != null) {
            String manufacturer = data.getStringExtra(AddElementActivity.EXTRA_MANUFACTURER);
            String model = data.getStringExtra(AddElementActivity.EXTRA_MODEL);
            String androidVersion = data.getStringExtra(AddElementActivity.EXTRA_ANDROID_VERSION);
            String www = data.getStringExtra(AddElementActivity.EXTRA_WWW);

            Element element = new Element(manufacturer, model, androidVersion, www);

            if (kodZadania == NEW_ELEMENT_ACTIVITY_REQUEST_CODE) {
                mElementViewModel.insert(element);
                Toast.makeText(this, "Dodano nowe urządzenie", Toast.LENGTH_SHORT).show();
            } else if (kodZadania == EDIT_ELEMENT_ACTIVITY_REQUEST_CODE) {
                int id = data.getIntExtra(AddElementActivity.EXTRA_ID, -1);
                if (id != -1) {
                    element.setId(id);
                    mElementViewModel.update(element);
                    Toast.makeText(this, "Zaktualizowano urządzenie", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }
}
