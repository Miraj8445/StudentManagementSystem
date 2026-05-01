package com.sms.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtils {

    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");

    public static String formatDate(Date date) {
        if (date == null) return "";
        try {
            return sdf.format(date);
        } catch (Exception e) {
            return "";
        }
    }

    public static Date parseDate(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) return null;
        try {
            return sdf.parse(dateStr);
        } catch (Exception e) {
            // Try fallback if stored in different format previously
            try {
                return new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
            } catch (Exception e2) {
                return null;
            }
        }
    }
}
