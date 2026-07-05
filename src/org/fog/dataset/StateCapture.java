package org.fog.dataset;

import org.cloudbus.cloudsim.core.CloudSim;
import org.fog.entities.FogDevice;

public class StateCapture {

    public static StateSnapshot capture(FogDevice device, int tupleId) {

        StateSnapshot snapshot = new StateSnapshot();

        // =========================
        // IDENTIFIERS
        // =========================
        snapshot.setTupleId(String.valueOf(tupleId));

        if (device == null) {
            snapshot.setDeviceId("UNKNOWN");
            snapshot.setTime(CloudSim.clock());
            return snapshot;
        }

        snapshot.setDeviceId(device.getName());
        snapshot.setTime(CloudSim.clock());

        // =========================
        // REAL COMPUTE STATE (HOST LEVEL)
        // =========================
        snapshot.setAvailableMips(device.getHost().getAvailableMips());
        snapshot.setTotalMips(device.getHost().getTotalMips());
        snapshot.setCpuUtilization(device.getHost().getUtilizationOfCpu());

        // =========================
        // ENERGY (FOGDEVICE LEVEL - CORRECT)
        // =========================
        try {
            snapshot.setEnergyConsumption(device.getEnergyConsumption());
        } catch (Exception e) {
            snapshot.setEnergyConsumption(0.0);
        }

        // =========================
        // QUEUE (SAFE MODE - IFOGSIM LIMITATION)
        // =========================
        snapshot.setQueueLength(0);

        snapshot.setLoadStatus("LIVE");

        // =========================
        // NETWORK FEATURES (PLACEHOLDER - NOT AVAILABLE IN BASE IFOGSIM)
        // =========================
        snapshot.setNetworkLatency(0.0);
        snapshot.setBandwidthUsage(0.0);
        snapshot.setEnergySlope(0.0);
        snapshot.setPathHopCount(1.0);

        // =========================
        // FLAG
        // =========================
        snapshot.setFromSimulation(true);

        return snapshot;
    }
}