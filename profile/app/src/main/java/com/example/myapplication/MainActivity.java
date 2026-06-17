package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageView aksprofil;

    TextView esmkarbar;
    TextView taghirnafar;
    TextView taghiresm;
    TextView taghirramz;

    Button khoroj;

    String username;
    String esm;
    String ramz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systembars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systembars.left, systembars.top, systembars.right, systembars.bottom);
            return insets;
        });

        aksprofil = findViewById(R.id.profileImage);
        esmkarbar = findViewById(R.id.userName);
        taghirnafar = findViewById(R.id.changeUserName);
        taghiresm = findViewById(R.id.changeName);
        taghirramz = findViewById(R.id.changePassword);
        khoroj = findViewById(R.id.logoutBtn);

        username = "محمدطاها راهزانی";
        esm = "محمدطاها";
        ramz = "123456";

        esmkarbar.setText(username);

        esmkarbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "نام کاربری", Toast.LENGTH_SHORT).show();
            }
        });

        taghirnafar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "نام کاربری", Toast.LENGTH_SHORT).show();
            }
        });

        taghiresm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "اسم", Toast.LENGTH_SHORT).show();
            }
        });

        taghirramz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "رمز", Toast.LENGTH_SHORT).show();
            }
        });

        khoroj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}