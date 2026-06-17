package com.example.daftarchemokhatabin;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText esm, shomare;
    Button ezafe;
    RecyclerView list;
    TextView tedad;

    ArrayList<String> etelaat;
    Adapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        esm = findViewById(R.id.esm);
        shomare = findViewById(R.id.shomare);
        ezafe = findViewById(R.id.ezafe);
        list = findViewById(R.id.list);
        tedad = findViewById(R.id.tedad);

        etelaat = new ArrayList<>();

        adapter = new Adapter(etelaat);

        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(adapter);

        ezafe.setOnClickListener(v -> {
            String name = esm.getText().toString();
            String phone = shomare.getText().toString();

            if (name.isEmpty()) {
                esm.setError("اسم را وارد کنید");
            } else if (phone.length() == 11) {
                etelaat.add(name + " - " + phone);
                adapter.notifyDataSetChanged();

                tedad.setText("تعداد مخاطبین: " + etelaat.size());

                esm.setText("");
                shomare.setText("");
            } else {
                shomare.setError("شماره باید 11 رقم باشد");
            }
        });
    }
}