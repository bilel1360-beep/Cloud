package org.fog.dataset;

public class SLAEvaluator {

    public boolean violatesDeadline(
            double completionTime,
            double deadline) {

        return completionTime > deadline;
    }

    public double calculateSlack(
            double completionTime,
            double deadline) {

        return deadline - completionTime;
    }
}