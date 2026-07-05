package org.fog.dataset;

import java.util.ArrayList;
import java.util.List;

public class ReplaySchedulerEngine {

    private final SchedulerDatasetExporter exporter;

    public ReplaySchedulerEngine(SchedulerDatasetExporter exporter) {
        this.exporter = exporter;
    }

    public CandidateOutcome scheduleTuple(
            long decisionId,
            String tupleId,
            List<StateSnapshot> snapshots) {

        List<CandidateOutcome> outcomes = new ArrayList<>();

        for (StateSnapshot snapshot : snapshots) {

            CandidateOutcome outcome = new CandidateOutcome();

            // =========================
            // IDENTIFIERS
            // =========================
            outcome.setDecisionId(decisionId);
            outcome.setTupleId(tupleId);
            outcome.setDeviceId(snapshot.getDeviceId());

            // =========================
            // FEATURES
            // =========================
            double cpu = snapshot.getCpuUtilization();
            double energy = snapshot.getEnergyConsumption();
            int queue = snapshot.getQueueLength();

            // =========================
            // PROXY EXECUTION MODEL
            // =========================
            double completionTime = (cpu * 10.0) + (queue * 2.0);
            outcome.setCompletionTime(completionTime);

            if (energy <= 0) {
                energy = cpu * 5.0;
            }

            outcome.setEnergyConsumed(energy);

            // =========================
            // SLA LOGIC
            // =========================
            boolean slaViolation = completionTime > 20.0;
            outcome.setDeadlineViolation(slaViolation);
            outcome.setQosMet(!slaViolation);

            // =========================
            // DEVICE INDEX
            // =========================
            int deviceIndex = extractDeviceIndex(snapshot.getDeviceId());
            outcome.setCandidateDeviceId(deviceIndex);

            // ✅ FIXED (boolean)
            outcome.setIsSelected(0);

            outcomes.add(outcome);
        }

        // =========================
        // SELECTION
        // =========================
        CandidateOutcome best = selectBest(outcomes);

        if (best != null) {
            best.setIsSelected(1);
        }

        // =========================
        // EXPORT
        // =========================
        for (CandidateOutcome outcome : outcomes) {
            exporter.append(outcome);
        }

        return best;
    }

    // =========================
    // DEVICE INDEX EXTRACTION
    // =========================
    private int extractDeviceIndex(String deviceId) {

        if (deviceId == null) return -1;

        try {
            return Integer.parseInt(deviceId.replaceAll("[^0-9]", ""));
        } catch (Exception e) {
            return deviceId.hashCode() % 1000;
        }
    }

    // =========================
    // SELECTION LOGIC
    // =========================
    private CandidateOutcome selectBest(List<CandidateOutcome> outcomes) {

        if (outcomes.isEmpty()) return null;

        CandidateOutcome best = outcomes.get(0);

        for (CandidateOutcome outcome : outcomes) {

            if (!outcome.isDeadlineViolation() && best.isDeadlineViolation()) {
                best = outcome;
                continue;
            }

            if (outcome.isDeadlineViolation() == best.isDeadlineViolation()) {
                if (outcome.getCompletionTime() < best.getCompletionTime()) {
                    best = outcome;
                }
            }
        }

        return best;
    }
}