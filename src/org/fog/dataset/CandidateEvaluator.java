package org.fog.dataset;

public class CandidateEvaluator {

    public CandidateOutcome evaluate(

            long decisionId,
            String tupleId,   // FIXED
            StateSnapshot snapshot,
            double tupleLength,
            double deadline) {

        CandidateOutcome outcome = new CandidateOutcome();

        // ===== IDENTIFIERS =====
        outcome.setDecisionId(decisionId);
        outcome.setTupleId(tupleId);
        outcome.setDeviceId(snapshot.getDeviceId());

        // keep internal mapping safe
        outcome.setCandidateDeviceId(
                snapshot.getDeviceId().hashCode()
        );

        // ===== CORE METRICS =====
        double completionTime =
                estimateCompletionTime(
                        tupleLength,
                        snapshot.getAvailableMips()
                );

        double energyConsumed =
                estimateEnergy(
                        tupleLength,
                        snapshot.getCpuUtilization()
                );

        outcome.setCompletionTime(completionTime);
        outcome.setEnergyConsumed(energyConsumed);

        // ===== SLA / QoS =====
        boolean violation = completionTime > deadline;

        outcome.setDeadlineViolation(violation);
        outcome.setQosMet(!violation);

        return outcome;
    }

    // ===== COMPLETION TIME MODEL =====
    private double estimateCompletionTime(
            double tupleLength,
            double availableMips) {

        if (availableMips <= 0) {
            return Double.MAX_VALUE;
        }

        return tupleLength / availableMips;
    }

    // ===== ENERGY MODEL =====
    private double estimateEnergy(
            double tupleLength,
            double cpuUtilization) {

        return tupleLength * (1.0 + cpuUtilization);
    }
}