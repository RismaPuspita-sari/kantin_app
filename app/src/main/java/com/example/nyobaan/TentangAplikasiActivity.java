package com.example.nyobaan;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TentangAplikasiActivity extends AppCompatActivity {
    private ImageButton backTentangApk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tentang_aplikasi);

        backTentangApk = findViewById(R.id.imgTentangApkArrowLeft);

        backTentangApk.setOnClickListener(v -> {
            Intent intent = new Intent(TentangAplikasiActivity.this, ProfilActivity.class);
            startActivity(intent);
        });
    }
}