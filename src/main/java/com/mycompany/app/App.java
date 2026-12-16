package com.mycompany.app;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class App {

    public static class LogReport {
        public final int totalLines;
        public final int infoCount;
        public final int warnCount;
        public final int errorCount;
        public final List<String> errorMessages;

        public LogReport(int totalLines, int infoCount, int warnCount, int errorCount, List<String> errorMessages) {
            this.totalLines = totalLines;
            this.infoCount = infoCount;
            this.warnCount = warnCount;
            this.errorCount = errorCount;
            this.errorMessages = errorMessages;
        }

        public String getHealthStatus() {
            if (errorCount >= 3) {
                return "CRITICAL";
            } else if (errorCount > 0 || warnCount >= 2) {
                return "DEGRADED";
            }
            return "HEALTHY";
        }
    }

    public static LogReport analyzeLines(List<String> lines) {
        int info = 0;
        int warn = 0;
        int error = 0;
        List<String> errors = new ArrayList<>();

        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) continue;

            if (trimmed.contains("[ERROR]")) {
                error++;
                errors.add(trimmed);
            } else if (trimmed.contains("[WARN]")) {
                warn++;
            } else if (trimmed.contains("[INFO]")) {
                info++;
            }
        }
        return new LogReport(lines.size(), info, warn, error, errors);
    }

    public static void main(String[] args) throws IOException {
        List<String> logLines;

        if (args.length > 0 && Files.exists(Path.of(args[0]))) {
            logLines = Files.readAllLines(Path.of(args[0]));
            System.out.println("Analyzing log file: " + args[0]);
        } else {
            System.out.println("No log file provided. Running on built-in sample server logs...");
            logLines = List.of(
                "2026-12-16 10:01:12 [INFO] Service started on port 8080",
                "2026-12-16 10:05:44 [INFO] Connected to database primary-db",
                "2026-12-16 10:12:03 [WARN] High memory usage detected: 82%",
                "2026-12-16 10:15:19 [ERROR] Connection timeout to payment-gateway",
                "2026-12-16 10:18:50 [WARN] Disk space running low on /var/log",
                "2026-12-16 10:21:05 [INFO] Scheduled health check completed"
            );
        }

        LogReport report = analyzeLines(logLines);

        System.out.println("=========================================");
        System.out.println("       SYSTEM HEALTH & LOG REPORT        ");
        System.out.println("=========================================");
        System.out.println("Total Lines Scanned : " + report.totalLines);
        System.out.println("INFO                : " + report.infoCount);
        System.out.println("WARN                : " + report.warnCount);
        System.out.println("ERROR               : " + report.errorCount);
        System.out.println("System Status       : " + report.getHealthStatus());
        System.out.println("-----------------------------------------");

        if (!report.errorMessages.isEmpty()) {
            System.out.println("Critical Errors Found:");
            for (String err : report.errorMessages) {
                System.out.println(" -> " + err);
            }
        }
    }
}
