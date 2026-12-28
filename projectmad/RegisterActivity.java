package com.um.projectmad;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etMatric, etFaculty, etEmail, etPassword;
    private Button btnRegister;
    private AuthSessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        sessionManager = new AuthSessionManager(this);

        etName = findViewById(R.id.etRegName);
        etMatric = findViewById(R.id.etRegMatric);
        etFaculty = findViewById(R.id.etRegFaculty);
        etEmail = findViewById(R.id.etRegEmail);
        etPassword = findViewById(R.id.etRegPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> handleRegister());
    }

    private void handleRegister() {
        String name = etName.getText().toString().trim();
        String matric = etMatric.getText().toString().trim();
        String faculty = etFaculty.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (TextUtils.isEmpty(name)) {
            etName.setError("Name is required");
            return;
        }
        if (TextUtils.isEmpty(matric)) {
            etMatric.setError("Matric ID is required");
            return;
        }
        if (TextUtils.isEmpty(faculty)) {
            etFaculty.setError("Faculty/College is required");
            return;
        }
        if (!sessionManager.isValidUmEmail(email)) {
            etEmail.setError("Use @siswa.um.edu.my or @um.edu.my");
            return;
        }
        if (password.length() < 6) {
            etPassword.setError("Minimum 6 characters");
            return;
        }

        boolean created = sessionManager.registerUser(name, matric, faculty, email, password);
        if (!created) {
            Toast.makeText(this, "Account already exists for this email.", Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(this, "Registration successful. Please log in.", Toast.LENGTH_SHORT).show();
        finish();
    }
}