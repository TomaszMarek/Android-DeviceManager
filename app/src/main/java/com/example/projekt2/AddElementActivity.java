package com.example.projekt2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddElementActivity extends AppCompatActivity {

    //Klucze używane do przesyłania danych między AddElementActivity a MainActivity.
    public static final String EXTRA_ID = "com.example.myapplication.EXTRA_ID";
    public static final String EXTRA_MANUFACTURER = "com.example.myapplication.EXTRA_MANUFACTURER";
    public static final String EXTRA_MODEL = "com.example.myapplication.EXTRA_MODEL";
    public static final String EXTRA_ANDROID_VERSION = "com.example.myapplication.EXTRA_ANDROID_VERSION";
    public static final String EXTRA_WWW = "com.example.myapplication.EXTRA_WWW";

    private EditText mEditManufacturerView;
    private EditText mEditModelView;
    private EditText mEditAndroidVersionView;
    private EditText mEditWwwView;
    private int id = -1; //nowy element

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_add);

        mEditManufacturerView = findViewById(R.id.edit_manufacturer);
        mEditModelView = findViewById(R.id.edit_model);
        mEditAndroidVersionView = findViewById(R.id.edit_android_version);
        mEditWwwView = findViewById(R.id.edit_www);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            id = extras.getInt(EXTRA_ID, -1);
            if (id != -1) {
                //edytujemy istniejacy element
                mEditManufacturerView.setText(extras.getString(EXTRA_MANUFACTURER));
                mEditModelView.setText(extras.getString(EXTRA_MODEL));
                mEditAndroidVersionView.setText(extras.getString(EXTRA_ANDROID_VERSION));
                mEditWwwView.setText(extras.getString(EXTRA_WWW));
            }
        }

        final Button buttonSave = findViewById(R.id.button_save);
        buttonSave.setOnClickListener(view -> {
            boolean isValid = true;
            if (TextUtils.isEmpty(mEditManufacturerView.getText())) {
                mEditManufacturerView.setError("Pole Manufactuter jest wymagane");
                isValid = false;
            }
            if (TextUtils.isEmpty(mEditModelView.getText())) {
                mEditModelView.setError("Pole Model jest wymagane");
                isValid = false;
            }
            if (TextUtils.isEmpty(mEditAndroidVersionView.getText())) {
                mEditAndroidVersionView.setError("Pole Android Version jest wymagane");
                isValid = false;
            }
            if (TextUtils.isEmpty(mEditWwwView.getText())) {
                mEditWwwView.setError("Pole WWW jest wymagane");
                isValid = false;
            }

            if (isValid) {
                Intent replyIntent = new Intent();
                if (id != -1) {
                    // edytujemy istniejacy element to dodatkowo o id trzeba przekazac.
                    replyIntent.putExtra(EXTRA_ID, id);
                }
                replyIntent.putExtra(EXTRA_MANUFACTURER, mEditManufacturerView.getText().toString());
                replyIntent.putExtra(EXTRA_MODEL, mEditModelView.getText().toString());
                replyIntent.putExtra(EXTRA_ANDROID_VERSION, mEditAndroidVersionView.getText().toString());
                replyIntent.putExtra(EXTRA_WWW, mEditWwwView.getText().toString());
                setResult(RESULT_OK, replyIntent);
                finish();
            }
        });

        final Button buttonCancel = findViewById(R.id.button_cancel);
        buttonCancel.setOnClickListener(view -> {
            Intent intent = new Intent(AddElementActivity.this, MainActivity.class);
            startActivity(intent);
        });

        final Button buttonWww = findViewById(R.id.button_www);
        buttonWww.setOnClickListener(view -> {
            String url = mEditWwwView.getText().toString();
            if (TextUtils.isEmpty(url)) {
                Toast.makeText(this, "Uzupelnij adres strony internetowej", Toast.LENGTH_SHORT).show();
            } else {
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "http://" + url;
                }
                //nowa intencja, url przekazany jako drugi argument
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(intent);
            }
        });
    }
}
