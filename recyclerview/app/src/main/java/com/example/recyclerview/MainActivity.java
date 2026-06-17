package com.example.recyclerview;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView list;
    ArrayList<String> esmha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        list = findViewById(R.id.list);

        esmha = new ArrayList<>();
        esmha.add("mamad");
        esmha.add("taha");
        esmha.add("benjamin");
        esmha.add("aboozar");
        esmha.add("reza");

        Adapter adapter = new Adapter(esmha);

        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(adapter);
    }
}