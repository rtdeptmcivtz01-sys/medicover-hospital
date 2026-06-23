package com.medicover.hospital.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.medicover.hospital.models.Patient;

import java.util.List;

@Dao
public interface PatientDao {
    @Insert
    void insertPatient(Patient patient);

    @Update
    void updatePatient(Patient patient);

    @Delete
    void deletePatient(Patient patient);

    @Query("SELECT * FROM patients ORDER BY id DESC")
    List<Patient> getAllPatients();

    @Query("SELECT * FROM patients WHERE patientId = :patientId LIMIT 1")
    Patient getPatientById(String patientId);

    @Query("SELECT * FROM patients WHERE status = :status")
    List<Patient> getPatientsByStatus(int status);

    @Query("DELETE FROM patients")
    void deleteAllPatients();
}
