package com.um.projectmad;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AlertBoardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alert_board);

        TextView tvAlert = findViewById(R.id.tvCurrentAlert);

        findViewById(R.id.btnNormal).setOnClickListener(v -> {
            tvAlert.setBackgroundColor(Color.parseColor("#2E7D32"));
            tvAlert.setText("NORMAL: Weather & campus drainage are clear.");
            Toast.makeText(this, "Alert updated: Normal", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnWarning).setOnClickListener(v -> {
            tvAlert.setBackgroundColor(Color.parseColor("#FFA000"));
            tvAlert.setText("HEAVY RAIN WARNING: Monitor KK12 & FSKTM drains.");
            Toast.makeText(this, "Alert updated: Heavy Rain Warning", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnFlood).setOnClickListener(v -> {
            tvAlert.setBackgroundColor(Color.parseColor("#C62828"));
            tvAlert.setText("FLOOD ALERT: Avoid low-lying UM roads & seek higher ground.");
            Toast.makeText(this, "Alert updated: Flood Alert", Toast.LENGTH_SHORT).show();
        });
    }
}