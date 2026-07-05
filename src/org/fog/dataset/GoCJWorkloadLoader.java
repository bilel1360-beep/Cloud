package org.fog.dataset;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class GoCJWorkloadLoader {

    public List<GoCJJob> load(String filePath) {

        List<GoCJJob> jobs = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(filePath))) {

            String line;
            long id = 1;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                GoCJJob job = new GoCJJob();

                job.setJobId(id++);

                job.setLength(
                        Long.parseLong(line));

                jobs.add(job);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return jobs;
    }
}