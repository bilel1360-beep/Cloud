package org.fog.dataset;

import java.util.Comparator;
import java.util.List;

public class Ranker {

    public CandidateOutcome rankAndSelect(List<CandidateOutcome> outcomes) {

        if (outcomes == null || outcomes.isEmpty()) {
            return null;
        }

        // =========================
        // COST FUNCTION
        // =========================
        for (CandidateOutcome o : outcomes) {

            double energy = o.getEnergyConsumed();
            double time = o.getCompletionTime();

            double slaPenalty = o.isDeadlineViolation() ? 1000.0 : 0.0;
            double qosPenalty = o.isQosMet() ? 0.0 : 500.0;

            double cost =
                    (0.5 * energy) +
                            (0.3 * time) +
                            slaPenalty +
                            qosPenalty;

            o.setFinalCost(cost);
        }

        // =========================
        // FIXED SORT LINE (IMPORTANT)
        // =========================
        outcomes.sort(
                Comparator.comparingDouble(o -> o.getFinalCost())
        );

        // =========================
        // SELECT BEST
        // =========================
        CandidateOutcome best = outcomes.get(0);
        best.setIsSelected(1);

        return best;
    }
}