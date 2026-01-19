package com.example.nyobaan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class ProfilActivity extends AppCompatActivity {
    private LinearLayout menuEditProfil;
    private LinearLayout menuTentangAplikasi;
    private MaterialButton btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);

        menuEditProfil = findViewById(R.id.menu_edit_profile);
        menuEditProfil.setOnClickListener(v -> {
            Intent intent = new Intent(ProfilActivity.this, EditProfilActivity.class);
            startActivity(intent);
        });

        // MENU TENTANG APLIKASI
        menuTentangAplikasi = findViewById(R.id.menu_notification);
        menuTentangAplikasi.setOnClickListener(v -> {
            Intent intent = new Intent(ProfilActivity.this, TentangAplikasiActivity.class);
            startActivity(intent);
        });

        // BUTTON LOGOUT
        btnLogout = findViewById(R.id.btn_logout);
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(ProfilActivity.this, LogoutActivity.class);
            startActivity(intent);

            // Optional: biar ga bisa balik ke profil
            finish();
        });
    }
}