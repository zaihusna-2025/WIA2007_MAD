package com.um.projectmad;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EmergencyActivity extends AppCompatActivity {

    private EmergencyContactAdapter adapter;
    private EmergencyContactDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency);

        dao = AppDatabase.getInstance(this).emergencyContactDao();

        RecyclerView rv = findViewById(R.id.rvContacts);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new EmergencyContactAdapter();
        rv.setAdapter(adapter);

        EditText etName = findViewById(R.id.etContactName);
        EditText etPhone = findViewById(R.id.etContactPhone);
        Button btnAdd = findViewById(R.id.btnAddContact);

        seedDefaultIfEmpty();
        refreshList();

        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(phone)) {
                Toast.makeText(this, "Isi nama dan nombor.", Toast.LENGTH_SHORT).show();
                return;
            }
            dao.insert(new EmergencyContact(name, phone, "Campus"));
            etName.setText("");
            etPhone.setText("");
            refreshList();
        });
    }

    private void seedDefaultIfEmpty() {
        if (dao.getAll().isEmpty()) {
            dao.insert(new EmergencyContact("Malaysia Emergency", "999", "National"));
            dao.insert(new EmergencyContact("UM Security", "0379673582", "Campus"));
        }
    }

    private void refreshList() {
        List<EmergencyContact> list = dao.getAll();
        adapter.setItems(list);
    }
}