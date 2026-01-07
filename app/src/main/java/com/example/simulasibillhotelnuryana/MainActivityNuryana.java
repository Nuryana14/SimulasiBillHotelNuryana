package com.example.simulasibillhotelnuryana;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivityNuryana extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_nuryana);

        findViewById(R.id.btnSimulasi).setOnClickListener(v ->
                startActivity(new Intent(this, SimulasiActivityNuryana.class)));

        findViewById(R.id.btnPetunjuk).setOnClickListener(v ->
                startActivity(new Intent(this, PetunjukActivityNuryana.class)));

        findViewById(R.id.btnTentang).setOnClickListener(v ->
                startActivity(new Intent(this, TentangActivityNuryana.class)));

        findViewById(R.id.btnExit).setOnClickListener(v -> finish());
    }
}
