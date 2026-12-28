package com.um.projectmad;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ChatbotActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatbot);

        TextView tvChat = findViewById(R.id.tvChat);
        EditText etPrompt = findViewById(R.id.etPrompt);
        Button btnAsk = findViewById(R.id.btnAsk);

        btnAsk.setOnClickListener(v -> {
            String q = etPrompt.getText().toString().trim();
            if (q.isEmpty()) return;
            tvChat.append("\nYou: " + q + "\nAI: " + reply(q.toLowerCase()) + "\n");
            etPrompt.setText("");
        });
    }

    private String reply(String q) {
        if (q.contains("call") || q.contains("security") || q.contains("999")) {
            return "Use Emergency Contacts for UM Security (03-7967 3582) or 999.";
        }
        if (q.contains("flood") || q.contains("rain")) {
            return "Move to higher ground, avoid low roads, and check Early Warning alerts.";
        }
        if (q.contains("drain") || q.contains("report")) {
            return "Submit location and notes in Campus Hazard & Incident Reporting.";
        }
        return "Stay safe indoors during storms and verify official campus advisories.";
    }
}
