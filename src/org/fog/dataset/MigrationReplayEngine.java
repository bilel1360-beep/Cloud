package org.fog.dataset;

import java.util.ArrayList;
import java.util.List;

public class MigrationReplayEngine {

    private final List<Double> rewards = new ArrayList<>();

    /**
     * MAIN ENTRY: evaluates migration decision using real state
     */
    public double evaluate(MigrationState state, MigrationAction action) {

        double reward = calculateReward(state, action);

        rewards.add(reward);

        return reward;
    }

    /**
     * CORE REWARD FUNCTION (FIXED FOR YOUR PROJECT)
     */
    private double calculateReward(
            MigrationState state,
            MigrationAction action) {

        double reward = 0.0;

        // ================= ENERGY COST (LOWER IS BETTER) =================
        reward -= (state.getSourceEnergy() + state.getDestEnergy());

        // ================= CPU LOAD =================
        reward -= (state.getSourceCpuUtilization() * 100);
        reward -= (state.getDestCpuUtilization() * 100);

        // ================= NETWORK COST =================
        reward -= (state.getNetworkDelay() * 20);
        reward -= (state.getBandwidthUsage() * 50);

        // ================= MIGRATION ACTION REWARD =================
        switch (action) {

            case NO_MIGRATION:
                reward += 5;
                break;

            case MIGRATE_TO_EDGE:
                reward += 10;
                break;

            case MIGRATE_TO_FOG:
                reward += 15;
                break;

            case MIGRATE_TO_CLOUD:
                reward += 8;
                break;
        }

        return reward;
    }

    /**
     * GET ALL REWARDS (FOR ANALYSIS / CSV EXPORT)
     */
    public List<Double> getRewards() {
        return rewards;
    }
}