package com.example.tugas2;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etPass, etConfirm;
    CheckBox cb1, cb2, cb3, cb4;
    Spinner spinner;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi ID
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPass = findViewById(R.id.etPass);
        etConfirm = findViewById(R.id.etConfirm);
        cb1 = findViewById(R.id.cb1);
        cb2 = findViewById(R.id.cb2);
        cb3 = findViewById(R.id.cb3);
        cb4 = findViewById(R.id.cb4);
        spinner = findViewById(R.id.spinner);
        btn = findViewById(R.id.btnSubmit);

        // SPINNER DATA (Volunteer Focus)
        String[] focusAreas = {
                "Select Focus Area",
                "Education & Literacy",
                "Health & Medical",
                "Environment",
                "Social Welfare"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, focusAreas);
        spinner.setAdapter(adapter);

        // KLIK TOMBOL
        btn.setOnClickListener(v -> validate());

        // LONG CLICK GIMMICK
        btn.setOnLongClickListener(v -> {
            Toast.makeText(this, "The world needs more people like you! 🌸", Toast.LENGTH_LONG).show();
            return true;
        });
    }

    private void validate() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String pass = etPass.getText().toString();
        String confirm = etConfirm.getText().toString();

        if (name.isEmpty()) {
            etName.setError("Name is required");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Please enter a valid email");
            return;
        }

        if (pass.length() < 6) {
            etPass.setError("Password too short (min 6 chars)");
            return;
        }

        if (!pass.equals(confirm)) {
            etConfirm.setError("Passwords do not match");
            return;
        }

        // VALIDASI CHECKBOX (MIN 3)
        int totalSkills = 0;
        if (cb1.isChecked()) totalSkills++;
        if (cb2.isChecked()) totalSkills++;
        if (cb3.isChecked()) totalSkills++;
        if (cb4.isChecked()) totalSkills++;

        if (totalSkills < 3) {
            Toast.makeText(this, "Please select at least 3 skills! 💪", Toast.LENGTH_SHORT).show();
            return;
        }

        // VALIDASI SPINNER
        if (spinner.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Please select a focus area", Toast.LENGTH_SHORT).show();
            return;
        }

        // DIALOG KONFIRMASI
        new AlertDialog.Builder(this)
                .setTitle("Final Step")
                .setMessage("Are you ready to join BLOOM & HELP? 💖")
                .setPositiveButton("READY!", (d, w) -> {
                    Toast.makeText(this, "Welcome to the family, " + name + "! 🎉", Toast.LENGTH_LONG).show();
                })
                .setNegativeButton("Wait...", null)
                .show();
    }
}