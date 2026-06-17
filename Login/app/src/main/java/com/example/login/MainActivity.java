package com.example.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText esm, email, ramz;
    Button vorod;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        esm = findViewById(R.id.esm);
        email = findViewById(R.id.email);
        ramz = findViewById(R.id.ramz);
        vorod = findViewById(R.id.vorod);

        vorod.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, SecondActivity.class);
            i.putExtra("esm", esm.getText().toString());
            i.putExtra("email", email.getText().toString());
            i.putExtra("ramz", ramz.getText().toString());
            startActivity(i);
        });
    }
}