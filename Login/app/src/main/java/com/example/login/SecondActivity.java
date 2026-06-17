package com.example.login;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView etelaat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        etelaat = findViewById(R.id.etelaat);

        String esm = getIntent().getStringExtra("esm");
        String email = getIntent().getStringExtra("email");
        String ramz = getIntent().getStringExtra("ramz");

        etelaat.setText("اسم: " + esm + "\nایمیل: " + email + "\nرمز: " + ramz);
    }
}