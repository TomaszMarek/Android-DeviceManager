package com.example.projekt2;

import android.content.Intent;
import android.os.Bundle;

import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity implements ElementListAdapter.OnItemClickListener {
    private ElementViewModel mElementViewModel;
    public static final int NEW_ELEMENT_ACTIVITY_REQUEST_CODE = 1; //dodanie nowego elementu
    public static final int EDIT_ELEMENT_ACTIVITY_REQUEST_CODE = 2; //edycja elementu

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

        //inicjalizacja elementviewmodel
        mElementViewModel = new ViewModelProvider(this).get(ElementViewModel.class);
       //ustawienie obserwatora
        // aktualizowanie adaptera gdy dane sie zmieniaja
        mElementViewModel.getAllElements().observe(this, adapter::setElements);


        FloatingActionButton fab = findViewById(R.id.fabMain);
        fab.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, AddElementActivity.class);
            startActivityForResult(intent, NEW_ELEMENT_ACTIVITY_REQUEST_CODE);
        });


        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false; // Nie obsługujemy przenoszenia.
            }

            //przesuniecie
            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                Element element = adapter.getElementAtPosition(position);
                mElementViewModel.delete(element);
            }
        });
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    @Override
    public void onItemClick(Element element) {
        // obsługa kliknięcia w element
        Intent intent = new Intent(MainActivity.this, AddElementActivity.class);
        intent.putExtra(AddElementActivity.EXTRA_ID, element.getId());
        intent.putExtra(AddElementActivity.EXTRA_MANUFACTURER, element.getManufacturer());
        intent.putExtra(AddElementActivity.EXTRA_MODEL, element.getModel());
        intent.putExtra(AddElementActivity.EXTRA_ANDROID_VERSION, element.getAndroidVersion());
        intent.putExtra(AddElementActivity.EXTRA_WWW, element.getWww());
        startActivityForResult(intent, EDIT_ELEMENT_ACTIVITY_REQUEST_CODE);
    }

    //sprawdza czy nowy czy dodany element zostal
    @Override
    public void onActivityResult(int kodZadania, int kodZakonczenia, Intent data) {
        super.onActivityResult(kodZadania, kodZakonczenia, data);


        Element element = new Element(data.getStringExtra(AddElementActivity.EXTRA_MANUFACTURER),
                data.getStringExtra(AddElementActivity.EXTRA_MODEL),
                data.getStringExtra(AddElementActivity.EXTRA_ANDROID_VERSION),
                data.getStringExtra(AddElementActivity.EXTRA_WWW));

        if (kodZadania == NEW_ELEMENT_ACTIVITY_REQUEST_CODE) {
            //dodaje
            mElementViewModel.insert(element);
        } else {
            element.setId(data.getIntExtra(AddElementActivity.EXTRA_ID, -1));
            mElementViewModel.update(element);
        }

    }
}