package org.fog.dataset;

import java.util.Collections;

public class DatasetGenerationTest {

    public static void main(String[] args) {

        System.out.println("Dataset Generation Test Started");

        // =========================
        // EXPORTER INIT
        // =========================
        SchedulerDatasetExporter exporter =
                new SchedulerDatasetExporter("scheduler_dataset.csv");

        exporter.writeHeader();

        DatasetBridge.init(exporter);

        CandidateEvaluator evaluator = new CandidateEvaluator();
        Ranker ranker = new Ranker();

        long decisionId = 1;

        // =========================
        // MAIN LOOP
        // =========================
        for (int tupleId = 1; tupleId <= 100; tupleId++) {

            // =========================
            // BASE OBJECT (INPUT)
            // =========================
            CandidateOutcome base = new CandidateOutcome();

            base.setTupleId(String.valueOf(tupleId));
            base.setDecisionId(decisionId);
            base.setDeviceId("FogDevice-1");

            // =========================
            // SIMULATED INPUT VALUES
            // =========================
            double submitTime = System.currentTimeMillis() + (tupleId * 5);

            base.setSubmitTime(submitTime);
            base.setStartTime(submitTime);
            base.setFinishTime(submitTime + Math.random() * 100);

            base.setCompletionTime(5 + Math.random() * 10);
            base.setWaitingTime(Math.random() * 5);

            base.setCpuUtilization(0.2 + Math.random() * 0.8);
            base.setEnergyConsumed(800 + Math.random() * 4200);

            boolean violation = Math.random() > 0.6;

            base.setDeadlineViolation(violation);
            base.setQosMet(!violation);
            base.setIsSelected(1);

            // =========================
            // EVALUATION STEP
            // =========================
            CandidateOutcome evaluated =
                    evaluator.evaluate(
                            decisionId,
                            String.valueOf(tupleId),
                            StateCapture.capture(null, tupleId),
                            5000,
                            10.0
                    );

            if (evaluated == null)
                continue;

            // =========================
            // RANKING STEP
            // =========================
            CandidateOutcome best =
                    ranker.rankAndSelect(
                            Collections.singletonList(evaluated)
                    );

            // =========================
            // EXPORT
            // =========================
            if (best != null) {
                exporter.append(best);
            }

            decisionId++;
        }

        System.out.println("scheduler_dataset.csv generated successfully");
    }
}