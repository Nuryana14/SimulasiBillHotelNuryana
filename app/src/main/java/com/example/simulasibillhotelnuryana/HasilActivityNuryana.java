package com.example.simulasibillhotelnuryana;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HasilActivityNuryana extends AppCompatActivity {

    TextView tvKotor, tvDiskon, tvPajak, tvLain, tvTotal;
    Button btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil_nuryana);

        tvKotor = findViewById(R.id.tvKotor);
        tvDiskon = findViewById(R.id.tvDiskon);
        tvPajak = findViewById(R.id.tvPajak);
        tvLain = findViewById(R.id.tvLain);
        tvTotal = findViewById(R.id.tvTotal);
        btnKembali = findViewById(R.id.btnKembali);

        // Ambil data dari intent
        double kotor = getIntent().getDoubleExtra("kotor", 0);
        double diskon = getIntent().getDoubleExtra("diskon", 0);
        double pajak = getIntent().getDoubleExtra("pajak", 0);
        double lain = getIntent().getDoubleExtra("lain", 0);
        double total = getIntent().getDoubleExtra("total", 0);

        tvKotor.setText("Biaya Kotor : Rp " + kotor);
        tvDiskon.setText("Diskon : Rp " + diskon);
        tvPajak.setText("Pajak : Rp " + pajak);
        tvLain.setText("Biaya Lainnya : Rp " + lain);
        tvTotal.setText("Total Bayar : Rp " + total);

        btnKembali.setOnClickListener(v -> finish());
    }
}
