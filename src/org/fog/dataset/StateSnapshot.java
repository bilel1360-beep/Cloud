package org.fog.dataset;

public class StateSnapshot {

    // ===== IDENTIFIERS =====
    private String tupleId;     // FIXED (was int)
    private String deviceId;    // FIXED (was int)
    private double time;

    // ===== COMPUTE RESOURCES =====
    private double availableMips;
    private double totalMips;
    private double cpuUtilization;

    // ===== ENERGY =====
    private double energyConsumption;

    // ===== SYSTEM LOAD =====
    private int queueLength;
    private String loadStatus;

    // ===== NEW (REQUIRED BY YOUR REQUIREMENT FILE) =====
    private double networkLatency;
    private double bandwidthUsage;
    private double energySlope;
    private double pathHopCount;
    private boolean fromSimulation = false;

    // getter
    public boolean isFromSimulation() {
        return fromSimulation;
    }

    // setter
    public void setFromSimulation(boolean fromSimulation) {
        this.fromSimulation = fromSimulation;
    }

    // ===== GETTERS & SETTERS =====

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

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }

    public double getAvailableMips() {
        return availableMips;
    }

    public void setAvailableMips(double availableMips) {
        this.availableMips = availableMips;
    }

    public double getTotalMips() {
        return totalMips;
    }

    public void setTotalMips(double totalMips) {
        this.totalMips = totalMips;
    }

    public double getCpuUtilization() {
        return cpuUtilization;
    }

    public void setCpuUtilization(double cpuUtilization) {
        this.cpuUtilization = cpuUtilization;
    }

    public double getEnergyConsumption() {
        return energyConsumption;
    }

    public void setEnergyConsumption(double energyConsumption) {
        this.energyConsumption = energyConsumption;
    }

    public int getQueueLength() {
        return queueLength;
    }

    public void setQueueLength(int queueLength) {
        this.queueLength = queueLength;
    }

    public String getLoadStatus() {
        return loadStatus;
    }

    public void setLoadStatus(String loadStatus) {
        this.loadStatus = loadStatus;
    }

    // ===== NEW GETTERS =====

    public double getNetworkLatency() {
        return networkLatency;
    }

    public void setNetworkLatency(double networkLatency) {
        this.networkLatency = networkLatency;
    }

    public double getBandwidthUsage() {
        return bandwidthUsage;
    }

    public void setBandwidthUsage(double bandwidthUsage) {
        this.bandwidthUsage = bandwidthUsage;
    }

    public double getEnergySlope() {
        return energySlope;
    }

    public void setEnergySlope(double energySlope) {
        this.energySlope = energySlope;
    }

    public double getPathHopCount() {
        return pathHopCount;
    }

    public void setPathHopCount(double pathHopCount) {
        this.pathHopCount = pathHopCount;
    }
}