package com.um.projectmad;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ReportActivity extends AppCompatActivity {

    private static final String PREF_REPORTS = "ecopulse_reports";
    private static final String KEY_LOG = "report_log";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        EditText etLocation = findViewById(R.id.etLocation);
        EditText etNotes = findViewById(R.id.etNotes);
        Button btnSubmit = findViewById(R.id.btnSubmitReport);
        TextView tvLog = findViewById(R.id.tvReportLog);

        SharedPreferences prefs = getSharedPreferences(PREF_REPORTS, MODE_PRIVATE);
        tvLog.setText("Submitted reports:\n" + prefs.getString(KEY_LOG, ""));

        btnSubmit.setOnClickListener(v -> {
            String loc = etLocation.getText().toString().trim();
            String notes = etNotes.getText().toString().trim();
            if (TextUtils.isEmpty(loc) || TextUtils.isEmpty(notes)) {
                Toast.makeText(this, "Fill in location and notes.", Toast.LENGTH_SHORT).show();
                return;
            }
            String entry = "• " + loc + ": " + notes + "\n";
            String updated = entry + prefs.getString(KEY_LOG, "");
            prefs.edit().putString(KEY_LOG, updated).apply();
            tvLog.setText("Submitted reports:\n" + updated);

            etLocation.setText("");
            etNotes.setText("");
            Toast.makeText(this, "Report logged.", Toast.LENGTH_SHORT).show();
        });
    }
}