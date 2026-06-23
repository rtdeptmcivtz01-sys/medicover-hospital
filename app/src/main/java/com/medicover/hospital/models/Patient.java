package com.medicover.hospital.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "patients")
public class Patient {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public String patientId;
    public String patientName;
    public long checkInTime;
    public long checkOutTime;
    public int status; // 0: checked-out, 1: checked-in

    public Patient() {
    }

    public Patient(String patientId, String patientName) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.status = 0;
        this.checkInTime = 0;
        this.checkOutTime = 0;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public long getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(long checkInTime) {
        this.checkInTime = checkInTime;
    }

    public long getCheckOutTime() {
        return checkOutTime;
    }

    public void setCheckOutTime(long checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    // Calculate turnaround time in minutes
    public long getTurnaroundTimeMinutes() {
        if (checkInTime == 0 || checkOutTime == 0) {
            return 0;
        }
        return (checkOutTime - checkInTime) / (1000 * 60);
    }
}
