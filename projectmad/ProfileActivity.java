package com.um.projectmad;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.material.switchmaterial.SwitchMaterial;

public class  ProfileActivity extends AppCompatActivity {

    private AuthSessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        sessionManager = new AuthSessionManager(this);

        TextView tvEmail = findViewById(R.id.tvProfileEmail);
        EditText etName = findViewById(R.id.etProfileName);
        EditText etMatric = findViewById(R.id.etProfileMatric);
        EditText etFaculty = findViewById(R.id.etProfileFaculty);
        SwitchMaterial switchDark = findViewById(R.id.switchDarkMode);
        Button btnSave = findViewById(R.id.btnSaveProfile);
        Button btnLogout = findViewById(R.id.btnLogout);

        tvEmail.setText("Email: " + sessionManager.getActiveEmail());
        etName.setText(sessionManager.getFullName());
        etMatric.setText(sessionManager.getMatricNo());
        etFaculty.setText(sessionManager.getFaculty());
        switchDark.setChecked(sessionManager.isDarkModeEnabled());

        switchDark.setOnCheckedChangeListener((buttonView, isChecked) -> {
            sessionManager.setDarkModeEnabled(isChecked);
            AppCompatDelegate.setDefaultNightMode(
                    isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
            );
        });

        btnSave.setOnClickListener(v -> {
            sessionManager.updateProfile(
                    etName.getText().toString(),
                    etMatric.getText().toString(),
                    etFaculty.getText().toString()
            );
            Toast.makeText(this, "Profile updated.", Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            sessionManager.logout();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
