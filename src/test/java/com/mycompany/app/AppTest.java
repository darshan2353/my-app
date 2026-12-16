package com.mycompany.app;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testHealthyLogs() {
        List<String> logs = List.of(
            "2026-12-16 [INFO] Boot complete",
            "2026-12-16 [INFO] Request handled in 12ms"
        );
        App.LogReport report = App.analyzeLines(logs);
        assertEquals(2, report.infoCount);
        assertEquals(0, report.errorCount);
        assertEquals("HEALTHY", report.getHealthStatus());
    }

    @Test
    public void testDegradedLogs() {
        List<String> logs = List.of(
            "2026-12-16 [INFO] Boot complete",
            "2026-12-16 [ERROR] Cache miss on node-2"
        );
        App.LogReport report = App.analyzeLines(logs);
        assertEquals(1, report.errorCount);
        assertEquals("DEGRADED", report.getHealthStatus());
    }

    @Test
    public void testCriticalLogs() {
        List<String> logs = List.of(
            "2026-12-16 [ERROR] DB connection refused",
            "2026-12-16 [ERROR] OutOfMemoryError in worker",
            "2026-12-16 [ERROR] Service unreachable"
        );
        App.LogReport report = App.analyzeLines(logs);
        assertEquals(3, report.errorCount);
        assertEquals("CRITICAL", report.getHealthStatus());
    }
}
