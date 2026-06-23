package com.medicover.hospital.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.medicover.hospital.R;
import com.medicover.hospital.database.PatientDatabase;
import com.medicover.hospital.models.Patient;
import com.medicover.hospital.utils.TimeUtils;

public class MainActivity extends AppCompatActivity {
    private EditText patientIdInput;
    private EditText patientNameInput;
    private Button checkInButton;
    private Button checkOutButton;
    private Button viewListButton;
    private PatientDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize database
        database = PatientDatabase.getInstance(this);

        // Initialize views
        patientIdInput = findViewById(R.id.patientIdInput);
        patientNameInput = findViewById(R.id.patientNameInput);
        checkInButton = findViewById(R.id.checkInButton);
        checkOutButton = findViewById(R.id.checkOutButton);
        viewListButton = findViewById(R.id.viewListButton);

        // Set listeners
        checkInButton.setOnClickListener(v -> handleCheckIn());
        checkOutButton.setOnClickListener(v -> handleCheckOut());
        viewListButton.setOnClickListener(v -> openPatientList());
    }

    private void handleCheckIn() {
        String patientId = patientIdInput.getText().toString().trim();
        String patientName = patientNameInput.getText().toString().trim();

        if (patientId.isEmpty() || patientName.isEmpty()) {
            Toast.makeText(this, "Please enter patient ID and name", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            Patient existingPatient = database.patientDao().getPatientById(patientId);
            Patient patient;

            if (existingPatient != null) {
                patient = existingPatient;
            } else {
                patient = new Patient(patientId, patientName);
            }

            patient.setCheckInTime(TimeUtils.getCurrentTime());
            patient.setStatus(1);

            if (existingPatient != null) {
                database.patientDao().updatePatient(patient);
            } else {
                database.patientDao().insertPatient(patient);
            }

            runOnUiThread(() -> {
                Toast.makeText(MainActivity.this, "Check-in successful for " + patientName,
                        Toast.LENGTH_SHORT).show();
                clearInputs();
            });
        }).start();
    }

    private void handleCheckOut() {
        String patientId = patientIdInput.getText().toString().trim();

        if (patientId.isEmpty()) {
            Toast.makeText(this, "Please enter patient ID", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            Patient patient = database.patientDao().getPatientById(patientId);

            if (patient == null) {
                runOnUiThread(() -> Toast.makeText(MainActivity.this,
                        "Patient not found", Toast.LENGTH_SHORT).show());
                return;
            }

            patient.setCheckOutTime(TimeUtils.getCurrentTime());
            patient.setStatus(0);
            database.patientDao().updatePatient(patient);

            long turnaroundMinutes = patient.getTurnaroundTimeMinutes();
            String turnaroundStr = TimeUtils.getTurnaroundTimeString(turnaroundMinutes);

            runOnUiThread(() -> {
                Toast.makeText(MainActivity.this,
                        "Check-out successful. Turnaround time: " + turnaroundStr,
                        Toast.LENGTH_SHORT).show();
                clearInputs();
            });
        }).start();
    }

    private void openPatientList() {
        Intent intent = new Intent(MainActivity.this, PatientListActivity.class);
        startActivity(intent);
    }

    private void clearInputs() {
        patientIdInput.setText("");
        patientNameInput.setText("");
    }
}
