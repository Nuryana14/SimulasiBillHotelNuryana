package com.example.simulasibillhotelnuryana;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class SimulasiActivityNuryana extends AppCompatActivity {

    EditText edtNama, edtLama, edtBiaya;
    Spinner spKamar;
    Button btnHitung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simulasi_nuryana);

        edtNama = findViewById(R.id.etNama);
        edtLama = findViewById(R.id.etLama);
        edtBiaya = findViewById(R.id.etBiayaLain);
        spKamar = findViewById(R.id.spKamar);
        btnHitung = findViewById(R.id.btnHitung);

        // DATA SPINNER KAMAR
        String[] kamar = {
                "K01 - Standard Room (250000)",
                "K02 - Deluxe Room (350000)",
                "K03 - Suite Room (450000)"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                kamar
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spKamar.setAdapter(adapter);

        btnHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hitungBill();
            }
        });
    }

    void hitungBill() {

        String nama = edtNama.getText().toString();
        int lama = Integer.parseInt(edtLama.getText().toString());
        int biayaLain = Integer.parseInt(edtBiaya.getText().toString());

        int tarif = 0;
        String tipeKamar = spKamar.getSelectedItem().toString();

        if (tipeKamar.contains("K01")) {
            tarif = 250000;
        } else if (tipeKamar.contains("K02")) {
            tarif = 350000;
        } else if (tipeKamar.contains("K03")) {
            tarif = 450000;
        }

        double biayaKotor = tarif * lama;
        double diskon = biayaKotor > 750000 ? biayaKotor * 0.10 : 0;
        double pajak = biayaKotor * 0.10;
        double totalBayar = (biayaKotor - diskon) + pajak + biayaLain;

        Intent intent = new Intent(this, HasilActivityNuryana.class);
        intent.putExtra("kotor", biayaKotor);
        intent.putExtra("diskon", diskon);
        intent.putExtra("pajak", pajak);
        intent.putExtra("lain", (double) biayaLain);
        intent.putExtra("total", totalBayar);

        startActivity(intent);
    }
}
