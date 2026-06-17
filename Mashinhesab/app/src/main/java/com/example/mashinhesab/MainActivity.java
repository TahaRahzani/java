package com.example.mashinhesab;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText adad1, adad2;
    Button jam, tafrigh, zarb, taghsim;
    TextView natije;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // اتصال به XML
        adad1 = findViewById(R.id.adad1);
        adad2 = findViewById(R.id.adad2);

        jam = findViewById(R.id.jam);
        tafrigh = findViewById(R.id.tafrigh);
        zarb = findViewById(R.id.zarb);
        taghsim = findViewById(R.id.taghsim);

        natije = findViewById(R.id.natije);

        // جمع
        jam.setOnClickListener(v -> {
            int a = Integer.parseInt(adad1.getText().toString());
            int b = Integer.parseInt(adad2.getText().toString());
            natije.setText(String.valueOf(a + b));
        });

        // تفریق
        tafrigh.setOnClickListener(v -> {
            int a = Integer.parseInt(adad1.getText().toString());
            int b = Integer.parseInt(adad2.getText().toString());
            natije.setText(String.valueOf(a - b));
        });

        // ضرب
        zarb.setOnClickListener(v -> {
            int a = Integer.parseInt(adad1.getText().toString());
            int b = Integer.parseInt(adad2.getText().toString());
            natije.setText(String.valueOf(a * b));
        });

        // تقسیم
        taghsim.setOnClickListener(v -> {
            int a = Integer.parseInt(adad1.getText().toString());
            int b = Integer.parseInt(adad2.getText().toString());

            if (b != 0) {
                natije.setText(String.valueOf(a / b));
            } else {
                natije.setText("تقسیم بر 0 تو ریاضیات تعریف نشده");
            }
        });
    }
}