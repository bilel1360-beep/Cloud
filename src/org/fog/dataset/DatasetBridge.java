package org.fog.dataset;

public class DatasetBridge {

    private static SchedulerDatasetExporter exporter;

    // =========================
    // INIT EXPORTER
    // =========================
    public static void init(SchedulerDatasetExporter exp) {
        exporter = exp;
    }

    // =========================
    // LOG SINGLE OUTCOME (FINAL FIX)
    // =========================
    public static void log(CandidateOutcome o) {

        if (exporter == null || o == null)
            return;

        exporter.append(o);
    }
}