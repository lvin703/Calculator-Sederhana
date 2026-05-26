package edu.uph.m24si2.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText angka1, angka2;
    Button btnTambah, btnKali, btnBagi;
    TextView hasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        angka1 = findViewById(R.id.angka1);
        angka2 = findViewById(R.id.angka2);

        btnTambah = findViewById(R.id.btnTambah);
        btnKali = findViewById(R.id.btnKali);
        btnBagi = findViewById(R.id.btnBagi);

        hasil = findViewById(R.id.hasil);

        btnTambah.setOnClickListener(v -> {

            double a = Double.parseDouble(angka1.getText().toString());
            double b = Double.parseDouble(angka2.getText().toString());

            double total = a + b;

            hasil.setText("Hasil : " + total);
        });

        btnKali.setOnClickListener(v -> {

            double a = Double.parseDouble(angka1.getText().toString());
            double b = Double.parseDouble(angka2.getText().toString());

            double total = a * b;

            hasil.setText("Hasil : " + total);
        });

        btnBagi.setOnClickListener(v -> {

            double a = Double.parseDouble(angka1.getText().toString());
            double b = Double.parseDouble(angka2.getText().toString());

            double total = a / b;

            hasil.setText("Hasil : " + total);
        });
    }
}