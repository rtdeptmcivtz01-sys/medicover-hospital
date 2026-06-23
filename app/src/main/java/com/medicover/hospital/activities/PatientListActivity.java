package com.medicover.hospital.activities;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.medicover.hospital.R;
import com.medicover.hospital.database.PatientDatabase;
import com.medicover.hospital.models.Patient;

import java.util.ArrayList;
import java.util.List;

public class PatientListActivity extends AppCompatActivity {
    private ListView patientListView;
    private PatientDatabase database;
    private PatientAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_list);

        database = PatientDatabase.getInstance(this);
        patientListView = findViewById(R.id.patientListView);

        loadPatients();
    }

    private void loadPatients() {
        new Thread(() -> {
            List<Patient> patients = database.patientDao().getAllPatients();
            runOnUiThread(() -> {
                adapter = new PatientAdapter(PatientListActivity.this, new ArrayList<>(patients));
                patientListView.setAdapter(adapter);
            });
        }).start();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadPatients();
    }
}
