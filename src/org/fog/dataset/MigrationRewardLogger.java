package org.fog.dataset;

public class MigrationRewardLogger {

    public void logReward(
            MigrationDecisionRecord record) {

        System.out.println(
                "Reward = "
                        + record.getReward());
    }
}