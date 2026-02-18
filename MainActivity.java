#MainActivity.java
package com.example.businesscardapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editName, editTitle, editPhone, editTwitter, editEmail;
    Button btnSave;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences("CardData", MODE_PRIVATE);

        editName = findViewById(R.id.editName);
        editTitle = findViewById(R.id.editTitle);
        editPhone = findViewById(R.id.editPhone);
        editTwitter = findViewById(R.id.editTwitter);
        editEmail = findViewById(R.id.editEmail);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("name", editName.getText().toString());
            editor.putString("title", editTitle.getText().toString());
            editor.putString("phone", editPhone.getText().toString());
            editor.putString("twitter", editTwitter.getText().toString());
            editor.putString("email", editEmail.getText().toString());
            editor.apply();

            startActivity(new Intent(MainActivity.this, CardDisplayActivity.class));
        });
    }
}