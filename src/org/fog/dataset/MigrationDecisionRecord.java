package org.fog.dataset;

public class MigrationDecisionRecord {

    private long decisionId;
    private MigrationAction action;
    private double reward;

    public long getDecisionId() {
        return decisionId;
    }

    public void setDecisionId(long decisionId) {
        this.decisionId = decisionId;
    }

    public MigrationAction getAction() {
        return action;
    }

    public void setAction(MigrationAction action) {
        this.action = action;
    }

    public double getReward() {
        return reward;
    }

    public void setReward(double reward) {
        this.reward = reward;
    }
}