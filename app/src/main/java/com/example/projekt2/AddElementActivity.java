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

    public static final String EXTRA_ID = "com.example.projekt2.EXTRA_ID";
    public static final String EXTRA_MANUFACTURER = "com.example.projekt2.EXTRA_MANUFACTURER";
    public static final String EXTRA_MODEL = "com.example.projekt2.EXTRA_MODEL";
    public static final String EXTRA_ANDROID_VERSION = "com.example.projekt2.EXTRA_ANDROID_VERSION";
    public static final String EXTRA_WWW = "com.example.projekt2.EXTRA_WWW";

    private EditText mEditManufacturerView;
    private EditText mEditModelView;
    private EditText mEditAndroidVersionView;
    private EditText mEditWwwView;
    private int id = -1;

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
                mEditManufacturerView.setError("Pole Producent jest wymagane");
                isValid = false;
            }
            if (TextUtils.isEmpty(mEditModelView.getText())) {
                mEditModelView.setError("Pole Model jest wymagane");
                isValid = false;
            }
            if (TextUtils.isEmpty(mEditAndroidVersionView.getText())) {
                mEditAndroidVersionView.setError("Pole Wersja Androida jest wymagane");
                isValid = false;
            }
            if (TextUtils.isEmpty(mEditWwwView.getText())) {
                mEditWwwView.setError("Pole WWW jest wymagane");
                isValid = false;
            }

            if (isValid) {
                Intent replyIntent = new Intent();
                if (id != -1) {
                    replyIntent.putExtra(EXTRA_ID, id);
                }
                replyIntent.putExtra(EXTRA_MANUFACTURER, mEditManufacturerView.getText().toString().trim());
                replyIntent.putExtra(EXTRA_MODEL, mEditModelView.getText().toString().trim());
                replyIntent.putExtra(EXTRA_ANDROID_VERSION, mEditAndroidVersionView.getText().toString().trim());
                replyIntent.putExtra(EXTRA_WWW, mEditWwwView.getText().toString().trim());
                setResult(RESULT_OK, replyIntent);
                finish();
            }
        });

        final Button buttonCancel = findViewById(R.id.button_cancel);
        buttonCancel.setOnClickListener(view -> {
            setResult(RESULT_CANCELED);
            finish();
        });

        final Button buttonWww = findViewById(R.id.button_www);
        buttonWww.setOnClickListener(view -> {
            String url = mEditWwwView.getText().toString().trim();
            if (TextUtils.isEmpty(url)) {
                Toast.makeText(this, "Uzupełnij adres strony internetowej", Toast.LENGTH_SHORT).show();
            } else {
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "https://" + url;
                }
                try {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    startActivity(intent);
                } catch (Exception e) {
                    Toast.makeText(this, "Nie można otworzyć podanego adresu URL", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
