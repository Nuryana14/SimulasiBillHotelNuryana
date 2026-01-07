package com.example.simulasibillhotelnuryana;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class PetunjukActivityNuryana extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_petunjuk_nuryana);
    }

    public void kembali(View v) {
        finish();
    }
}
