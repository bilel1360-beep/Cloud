package org.fog.dataset;

import java.util.ArrayList;
import java.util.List;

public class WorkloadScheduler {

    private final GoCJWorkloadLoader loader;

    public WorkloadScheduler(
            GoCJWorkloadLoader loader) {

        this.loader = loader;
    }

    public void schedule(
            String datasetFile) {

        List<GoCJJob> jobs =
                loader.load(datasetFile);

        System.out.println(
                "Loaded jobs: "
                        + jobs.size());

        SchedulerDatasetExporter exporter =
                new SchedulerDatasetExporter(
                        "scheduler_dataset.csv");

        exporter.writeHeader();

        ReplaySchedulerEngine engine =
                new ReplaySchedulerEngine(
                        exporter);

        long decisionId = 1;

        for (GoCJJob job : jobs) {

            List<StateSnapshot> snapshots =
                    new ArrayList<>();

            engine.scheduleTuple(
                    decisionId++,
                    "job-" + job.getJobId(),
                    snapshots
            );
        }
    }
}