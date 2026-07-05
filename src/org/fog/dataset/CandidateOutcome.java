package org.fog.dataset;

public class CandidateOutcome {

    // =========================
    // IDENTIFIERS
    // =========================
    private long decisionId;
    private String tupleId;
    private String deviceId;
    private int candidateDeviceId;

    // =========================
    // PERFORMANCE METRICS
    // =========================
    private double completionTime;
    private double energyConsumed;

    private boolean deadlineViolation;
    private boolean qosMet;

    private int isSelected;

    // =========================
    // COST FUNCTION (REQUIRED BY RANKER)
    // =========================
    private double finalCost;

    // =========================
    // CPU METRIC (FIX YOUR ERROR)
    // =========================
    private double cpuUtilization;

    // =========================
    // EXECUTION TIMING (REAL SIMULATION TRACE)
    // =========================
    private double submitTime;
    private double startTime;
    private double finishTime;
    private double waitingTime;

    // =========================
    // SLA PENALTY (OPTIONAL BUT USEFUL)
    // =========================
    private double slaPenalty;

    // =========================
    // GETTERS & SETTERS
    // =========================

    public long getDecisionId() {
        return decisionId;
    }

    public void setDecisionId(long decisionId) {
        this.decisionId = decisionId;
    }

    public String getTupleId() {
        return tupleId;
    }

    public void setTupleId(String tupleId) {
        this.tupleId = tupleId;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public int getCandidateDeviceId() {
        return candidateDeviceId;
    }

    public void setCandidateDeviceId(int candidateDeviceId) {
        this.candidateDeviceId = candidateDeviceId;
    }

    public double getCompletionTime() {
        return completionTime;
    }

    public void setCompletionTime(double completionTime) {
        this.completionTime = completionTime;
    }

    public double getEnergyConsumed() {
        return energyConsumed;
    }

    public void setEnergyConsumed(double energyConsumed) {
        this.energyConsumed = energyConsumed;
    }

    public boolean isDeadlineViolation() {
        return deadlineViolation;
    }

    public void setDeadlineViolation(boolean deadlineViolation) {
        this.deadlineViolation = deadlineViolation;
    }

    public boolean isQosMet() {
        return qosMet;
    }

    public void setQosMet(boolean qosMet) {
        this.qosMet = qosMet;
    }

    public int getIsSelected() {
        return isSelected;
    }

    public void setIsSelected(int isSelected) {
        this.isSelected = isSelected;
    }

    // =========================
    // COST FUNCTION
    // =========================
    public double getFinalCost() {
        return finalCost;
    }

    public void setFinalCost(double finalCost) {
        this.finalCost = finalCost;
    }

    // =========================
    // CPU UTILIZATION (FIXED ERROR)
    // =========================
    public double getCpuUtilization() {
        return cpuUtilization;
    }

    public void setCpuUtilization(double cpuUtilization) {
        this.cpuUtilization = cpuUtilization;
    }

    // =========================
    // EXECUTION TIMING
    // =========================

    public double getSubmitTime() {
        return submitTime;
    }

    public void setSubmitTime(double submitTime) {
        this.submitTime = submitTime;
    }

    public double getStartTime() {
        return startTime;
    }

    public void setStartTime(double startTime) {
        this.startTime = startTime;
    }

    public double getFinishTime() {
        return finishTime;
    }

    public void setFinishTime(double finishTime) {
        this.finishTime = finishTime;
    }

    public double getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(double waitingTime) {
        this.waitingTime = waitingTime;
    }

    // =========================
    // SLA
    // =========================
    public double getSlaPenalty() {
        return slaPenalty;
    }

    public void setSlaPenalty(double slaPenalty) {
        this.slaPenalty = slaPenalty;
    }
}