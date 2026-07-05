package org.fog.dataset;

import org.cloudbus.cloudsim.core.CloudSim;
import org.fog.entities.FogDevice;

/**
 * MigrationStateCapture
 *
 * Captures REAL live FogDevice state before a migration/rescheduling decision.
 * This version is written according to your actual FogDevice.java file.
 */
public class MigrationStateCapture {

    private MigrationStateCapture() {
        // Utility class
    }

    public static MigrationState capture(
            FogDevice source,
            FogDevice destination,
            int tupleId
    ) {

        MigrationState state = new MigrationState();

        state.setTupleId(tupleId);
        state.setTime(CloudSim.clock());

        if (source == null || destination == null) {
            return state;
        }

        state.setSourceDeviceId(source.getId());
        state.setDestinationDeviceId(destination.getId());

        // ================= SOURCE DEVICE LIVE STATE =================
        state.setSourceCpuUtilization(getCpuUtilization(source));
        state.setSourceEnergy(getEnergy(source));
        state.setSourceAvailableMips(getAvailableMips(source));
        state.setSourceQueueLength(getQueueLength(source));

        // ================= DESTINATION DEVICE LIVE STATE =================
        state.setDestCpuUtilization(getCpuUtilization(destination));
        state.setDestEnergy(getEnergy(destination));
        state.setDestAvailableMips(getAvailableMips(destination));
        state.setDestQueueLength(getQueueLength(destination));

        // ================= NETWORK / MIGRATION CONTEXT =================
        state.setNetworkDelay(calculateNetworkDelay(source, destination));
        state.setBandwidthUsage(calculateBandwidthUsage(source, destination));
        state.setEstimatedMigrationCost(calculateMigrationCost(source, destination, state));

        return state;
    }

    private static double getCpuUtilization(FogDevice device) {
        try {
            if (device.getHost() == null) {
                return 0.0;
            }

            double utilization = device.getHost().getUtilizationOfCpu();

            if (utilization < 0.0) {
                return 0.0;
            }

            if (utilization > 1.0) {
                return 1.0;
            }

            return utilization;

        } catch (Exception e) {
            return 0.0;
        }
    }

    private static double getEnergy(FogDevice device) {
        try {
            return device.getEnergyConsumption();
        } catch (Exception e) {
            return 0.0;
        }
    }

    private static double getAvailableMips(FogDevice device) {
        try {
            if (device.getHost() == null) {
                return 0.0;
            }

            double totalMips = device.getHost().getTotalMips();
            double utilization = getCpuUtilization(device);

            return totalMips * (1.0 - utilization);

        } catch (Exception e) {
            return 0.0;
        }
    }

    /**
     * This uses YOUR real FogDevice queues:
     * - northTupleQueue
     * - southTupleQueue
     * - clusterTupleQueue
     */
    private static int getQueueLength(FogDevice device) {
        int queueLength = 0;

        try {
            if (device.getNorthTupleQueue() != null) {
                queueLength += device.getNorthTupleQueue().size();
            }
        } catch (Exception ignored) {
        }

        try {
            if (device.getSouthTupleQueue() != null) {
                queueLength += device.getSouthTupleQueue().size();
            }
        } catch (Exception ignored) {
        }

        try {
            if (device.getClusterTupleQueue() != null) {
                queueLength += device.getClusterTupleQueue().size();
            }
        } catch (Exception ignored) {
        }

        return queueLength;
    }

    private static double calculateNetworkDelay(FogDevice source, FogDevice destination) {
        double delay = 0.0;

        try {
            delay += source.getUplinkLatency();
        } catch (Exception ignored) {
        }

        try {
            delay += destination.getUplinkLatency();
        } catch (Exception ignored) {
        }

        try {
            if (source.isNorthLinkBusy()) {
                delay += 1.0;
            }
        } catch (Exception ignored) {
        }

        try {
            if (source.isSouthLinkBusy()) {
                delay += 1.0;
            }
        } catch (Exception ignored) {
        }

        try {
            if (destination.isNorthLinkBusy()) {
                delay += 1.0;
            }
        } catch (Exception ignored) {
        }

        try {
            if (destination.isSouthLinkBusy()) {
                delay += 1.0;
            }
        } catch (Exception ignored) {
        }

        return delay;
    }

    private static double calculateBandwidthUsage(FogDevice source, FogDevice destination) {
        double bandwidthUsage = 0.0;

        try {
            if (source.getUplinkBandwidth() > 0) {
                bandwidthUsage += 1.0 / source.getUplinkBandwidth();
            }
        } catch (Exception ignored) {
        }

        try {
            if (source.getDownlinkBandwidth() > 0) {
                bandwidthUsage += 1.0 / source.getDownlinkBandwidth();
            }
        } catch (Exception ignored) {
        }

        try {
            if (destination.getUplinkBandwidth() > 0) {
                bandwidthUsage += 1.0 / destination.getUplinkBandwidth();
            }
        } catch (Exception ignored) {
        }

        try {
            if (destination.getDownlinkBandwidth() > 0) {
                bandwidthUsage += 1.0 / destination.getDownlinkBandwidth();
            }
        } catch (Exception ignored) {
        }

        return bandwidthUsage;
    }

    private static double calculateMigrationCost(
            FogDevice source,
            FogDevice destination,
            MigrationState state
    ) {

        double cpuGap = Math.abs(
                state.getSourceCpuUtilization()
                        - state.getDestCpuUtilization()
        );

        double queueGap = Math.abs(
                state.getSourceQueueLength()
                        - state.getDestQueueLength()
        );

        double energyGap = Math.abs(
                state.getSourceEnergy()
                        - state.getDestEnergy()
        );

        double networkDelay = state.getNetworkDelay();
        double bandwidthUsage = state.getBandwidthUsage();

        return (cpuGap * 10.0)
                + (queueGap * 2.0)
                + (energyGap * 0.01)
                + networkDelay
                + bandwidthUsage;
    }
}