package org.fog.dataset;

public class SchedulerDecisionRecord {

    private long decisionId;
    private int tupleId;
    private int selectedDeviceId;
    private double decisionTime;

    public long getDecisionId() {
        return decisionId;
    }

    public void setDecisionId(long decisionId) {
        this.decisionId = decisionId;
    }

    public int getTupleId() {
        return tupleId;
    }

    public void setTupleId(int tupleId) {
        this.tupleId = tupleId;
    }

    public int getSelectedDeviceId() {
        return selectedDeviceId;
    }

    public void setSelectedDeviceId(int selectedDeviceId) {
        this.selectedDeviceId = selectedDeviceId;
    }

    public double getDecisionTime() {
        return decisionTime;
    }

    public void setDecisionTime(double decisionTime) {
        this.decisionTime = decisionTime;
    }
}