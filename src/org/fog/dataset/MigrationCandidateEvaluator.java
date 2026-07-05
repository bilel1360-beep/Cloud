package org.fog.dataset;

public class MigrationCandidateEvaluator {

    public double evaluate(MigrationState state, MigrationAction action) {

        double score = 0.0;

        // ================= ENERGY (LOWER IS BETTER) =================
        score += state.getSourceEnergy();
        score += state.getDestEnergy();

        // ================= CPU UTILIZATION =================
        score += state.getSourceCpuUtilization() * 100;
        score += state.getDestCpuUtilization() * 100;

        // ================= NETWORK COST =================
        score += state.getNetworkDelay() * 20;
        score += state.getBandwidthUsage() * 50;

        // ================= ACTION BASED REWARD =================
        switch (action) {

            case NO_MIGRATION:
                score -= 5;
                break;

            case MIGRATE_TO_EDGE:
                score += 2;
                break;

            case MIGRATE_TO_FOG:
                score += 5;
                break;

            case MIGRATE_TO_CLOUD:
                score += 10;
                break;
        }

        return score;
    }
}