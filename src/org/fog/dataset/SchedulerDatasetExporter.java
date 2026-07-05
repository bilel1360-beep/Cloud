package org.fog.dataset;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class SchedulerDatasetExporter {

    private BufferedWriter writer;
    private String fileName;

    public SchedulerDatasetExporter(String fileName) {
        this.fileName = fileName;
    }

    public void writeHeader() {
        try {
            writer = new BufferedWriter(new FileWriter(fileName));

            writer.write("decision_id,tuple_id,candidate_device_id,completion_time,energy,deadline,qos_met,is_selected");
            writer.newLine();
            writer.flush();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void append(CandidateOutcome o) {
        try {
            if (writer == null) {
                writer = new BufferedWriter(new FileWriter(fileName, true));
            }

            writer.write(
                    o.getDecisionId() + "," +
                            o.getTupleId() + "," +
                            o.getDeviceId() + "," +
                            o.getCompletionTime() + "," +
                            o.getEnergyConsumed() + "," +
                            o.isDeadlineViolation() + "," +
                            o.isQosMet() + "," +
                            o.getIsSelected()
            );

            writer.newLine();
            writer.flush();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}