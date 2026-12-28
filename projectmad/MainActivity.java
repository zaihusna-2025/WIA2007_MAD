package com.um.projectmad;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        AuthSessionManager sessionManager = new AuthSessionManager(this);
        if (!sessionManager.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        TextView tvGreeting = findViewById(R.id.tvMainGreeting);
        tvGreeting.setText("Welcome, " + sessionManager.getFullName());

        findViewById(R.id.cardAlerts).setOnClickListener(v ->
                startActivity(new Intent(this, AlertBoardActivity.class)));
        findViewById(R.id.cardReport).setOnClickListener(v ->
                startActivity(new Intent(this, ReportActivity.class)));
        findViewById(R.id.cardEmergency).setOnClickListener(v ->
                startActivity(new Intent(this, EmergencyActivity.class)));
        findViewById(R.id.cardEducation).setOnClickListener(v ->
                startActivity(new Intent(this, EducationActivity.class)));
        findViewById(R.id.cardChatbot).setOnClickListener(v ->
                startActivity(new Intent(this, ChatbotActivity.class)));

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setSelectedItemId(R.id.nav_home);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            } else if (id == R.id.nav_alerts) {
                startActivity(new Intent(this, AlertBoardActivity.class));
                return true;
            }
            return false;
        });
    }
}