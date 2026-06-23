package com.medicover.hospital.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.medicover.hospital.models.Patient;

@Database(entities = {Patient.class}, version = 1)
public abstract class PatientDatabase extends RoomDatabase {
    public abstract PatientDao patientDao();

    private static PatientDatabase instance;

    public static synchronized PatientDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                    PatientDatabase.class, "patient_database")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
