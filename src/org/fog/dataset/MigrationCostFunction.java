package org.fog.dataset;

public class MigrationCostFunction {

    public double calculateCost(

            double energy,

            double latency,

            double migrationOverhead) {

        return energy
                + latency
                + migrationOverhead;
    }
}