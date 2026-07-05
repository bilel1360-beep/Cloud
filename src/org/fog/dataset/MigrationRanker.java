package org.fog.dataset;

import java.util.Map;

public class MigrationRanker {

    public MigrationAction selectBest(

            Map<MigrationAction, Double> scores) {

        MigrationAction best = null;

        double minScore =
                Double.MAX_VALUE;

        for (MigrationAction action :
                scores.keySet()) {

            double score =
                    scores.get(action);

            if (score < minScore) {

                minScore = score;

                best = action;
            }
        }

        return best;
    }
}