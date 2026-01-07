package com.example.simulasibillhotelnuryana;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class TentangActivityNuryana extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tentang_nuryana);
    }

    public void kembali(View v) {
        finish();
    }
}
