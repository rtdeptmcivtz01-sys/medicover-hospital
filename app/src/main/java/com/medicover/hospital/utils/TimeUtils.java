package com.medicover.hospital.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TimeUtils {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat(
            "yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    private static final SimpleDateFormat timeFormat = new SimpleDateFormat(
            "HH:mm:ss", Locale.getDefault());

    public static long getCurrentTime() {
        return System.currentTimeMillis();
    }

    public static String formatTime(long timestamp) {
        return timeFormat.format(new Date(timestamp));
    }

    public static String formatDateTime(long timestamp) {
        return dateFormat.format(new Date(timestamp));
    }

    public static long calculateTurnaroundTimeMinutes(long checkInTime, long checkOutTime) {
        if (checkInTime == 0 || checkOutTime == 0) {
            return 0;
        }
        return (checkOutTime - checkInTime) / (1000 * 60);
    }

    public static String getTurnaroundTimeString(long minutes) {
        if (minutes == 0) {
            return "N/A";
        }
        long hours = minutes / 60;
        long mins = minutes % 60;
        if (hours > 0) {
            return hours + "h " + mins + "m";
        } else {
            return mins + "m";
        }
    }
}
