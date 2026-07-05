package org.fog.dataset;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ReschedulerDatasetExporter {

    private final String fileName;

    public ReschedulerDatasetExporter(
            String fileName) {

        this.fileName = fileName;
    }

    public void append(
            MigrationDecisionRecord record) {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(
                                     fileName,
                                     true))) {

            writer.write(
                    record.getDecisionId()
                            + ","
                            + record.getAction()
                            + ","
                            + record.getReward());

            writer.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}