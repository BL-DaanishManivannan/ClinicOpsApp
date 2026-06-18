package com.clinicops.service;

import com.clinicops.model.AuditLog;

import java.util.ArrayList;
import java.util.List;

public class AuditService {
    private static final List<AuditLog> logs = new ArrayList<>();

    public static void loadLogs(List<AuditLog> loaded) {
        logs.clear();
        logs.addAll(loaded);
    }

    public static void logAction(String actor, String action, String details) {
        AuditLog log = new AuditLog(actor, action, details);
        logs.add(log);
    }

    public static void displayLogs() {
        System.out.println("\n--- Audit Logs ---");
        if (logs.isEmpty()) {
            System.out.println("No logs recorded yet.");
            return;
        }
        for (AuditLog log : logs) {
            System.out.println(log);
        }
    }

    public static List<AuditLog> getLogs() {
        return logs;
    }
}
