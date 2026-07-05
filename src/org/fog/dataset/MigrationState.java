package org.fog.dataset;

/**
 * MigrationState represents system snapshot BEFORE migration decision.
 * This is used for RL-based or ML-based rescheduling.
 */
public class MigrationState {

    // ===== IDENTIFIERS =====
    private int tupleId;
    private int sourceDeviceId;
    private int destinationDeviceId;
    private double time;

    // ===== SOURCE DEVICE STATE =====
    private double sourceCpuUtilization;
    private double sourceEnergy;
    private double sourceAvailableMips;
    private int sourceQueueLength;

    // ===== DESTINATION DEVICE STATE =====
    private double destCpuUtilization;
    private double destEnergy;
    private double destAvailableMips;
    private int destQueueLength;

    // ===== NETWORK / MIGRATION CONTEXT =====
    private double estimatedMigrationCost;
    private double networkDelay;
    private double bandwidthUsage;

    // ===== GETTERS & SETTERS =====

    public int getTupleId() {
        return tupleId;
    }

    public void setTupleId(int tupleId) {
        this.tupleId = tupleId;
    }

    public int getSourceDeviceId() {
        return sourceDeviceId;
    }

    public void setSourceDeviceId(int sourceDeviceId) {
        this.sourceDeviceId = sourceDeviceId;
    }

    public int getDestinationDeviceId() {
        return destinationDeviceId;
    }

    public void setDestinationDeviceId(int destinationDeviceId) {
        this.destinationDeviceId = destinationDeviceId;
    }

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }

    public double getSourceCpuUtilization() {
        return sourceCpuUtilization;
    }

    public void setSourceCpuUtilization(double sourceCpuUtilization) {
        this.sourceCpuUtilization = sourceCpuUtilization;
    }

    public double getSourceEnergy() {
        return sourceEnergy;
    }

    public void setSourceEnergy(double sourceEnergy) {
        this.sourceEnergy = sourceEnergy;
    }

    public double getSourceAvailableMips() {
        return sourceAvailableMips;
    }

    public void setSourceAvailableMips(double sourceAvailableMips) {
        this.sourceAvailableMips = sourceAvailableMips;
    }

    public int getSourceQueueLength() {
        return sourceQueueLength;
    }

    public void setSourceQueueLength(int sourceQueueLength) {
        this.sourceQueueLength = sourceQueueLength;
    }

    public double getDestCpuUtilization() {
        return destCpuUtilization;
    }

    public void setDestCpuUtilization(double destCpuUtilization) {
        this.destCpuUtilization = destCpuUtilization;
    }

    public double getDestEnergy() {
        return destEnergy;
    }

    public void setDestEnergy(double destEnergy) {
        this.destEnergy = destEnergy;
    }

    public double getDestAvailableMips() {
        return destAvailableMips;
    }

    public void setDestAvailableMips(double destAvailableMips) {
        this.destAvailableMips = destAvailableMips;
    }

    public int getDestQueueLength() {
        return destQueueLength;
    }

    public void setDestQueueLength(int destQueueLength) {
        this.destQueueLength = destQueueLength;
    }

    public double getEstimatedMigrationCost() {
        return estimatedMigrationCost;
    }

    public void setEstimatedMigrationCost(double estimatedMigrationCost) {
        this.estimatedMigrationCost = estimatedMigrationCost;
    }

    public double getNetworkDelay() {
        return networkDelay;
    }

    public void setNetworkDelay(double networkDelay) {
        this.networkDelay = networkDelay;
    }

    public double getBandwidthUsage() {
        return bandwidthUsage;
    }

    public void setBandwidthUsage(double bandwidthUsage) {
        this.bandwidthUsage = bandwidthUsage;
    }
}