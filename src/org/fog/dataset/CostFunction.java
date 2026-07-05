package org.fog.dataset;

public class CostFunction {

    private static final double ENERGY_WEIGHT = 0.6;
    private static final double SLA_PENALTY = 1000.0;

    public double calculateCost(
            CandidateOutcome outcome) {

        double cost =
                ENERGY_WEIGHT *
                        outcome.getEnergyConsumed();

        if (outcome.isDeadlineViolation()) {
            cost += SLA_PENALTY;
        }

        return cost;
    }
}