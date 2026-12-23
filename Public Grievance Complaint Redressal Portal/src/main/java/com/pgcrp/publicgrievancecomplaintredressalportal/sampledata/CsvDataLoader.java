
package com.pgcrp.publicgrievancecomplaintredressalportal.sampledata;

import com.pgcrp.publicgrievancecomplaintredressalportal.model.Citizen;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.FieldWorker;
import com.pgcrp.publicgrievancecomplaintredressalportal.repository.CitizenRepository;
import com.pgcrp.publicgrievancecomplaintredressalportal.repository.FieldWorkerRepository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class CsvDataLoader {

    public static void loadCitizens(CitizenRepository repository) {

        try (BufferedReader reader = getReader("data/citizens.csv")) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.isBlank()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 5) {
                    throw new IllegalArgumentException(
                            "Invalid citizen CSV row: " + line
                    );
                }

                Citizen citizen = new Citizen(
                        data[0].trim(),
                        data[1].trim(),
                        data[2].trim(),
                        data[3].trim(),
                        data[4].trim()
                );

                if (!repository.existsById(citizen.getCitizenId())
                        && !repository.existsByEmail(citizen.getEmail())) {

                    repository.save(citizen);
                }
            }

            System.out.println("Citizens loaded successfully.");

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to load citizens.csv", e
            );
        }
    }

    public static void loadFieldWorkers(FieldWorkerRepository repository) {

        try (BufferedReader reader = getReader("data/fieldworkers.csv")) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.isBlank()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 6) {
                    throw new IllegalArgumentException(
                            "Invalid field worker CSV row: " + line
                    );
                }

                FieldWorker worker = new FieldWorker(
                        data[0].trim(),
                        data[1].trim(),
                        data[2].trim(),
                        data[3].trim(),
                        data[4].trim(),
                        Boolean.parseBoolean(data[5].trim())
                );

                if (!repository.existsById(worker.getWorkerId())
                        && !repository.existsByEmail(worker.getEmail())) {

                    repository.save(worker);
                }
            }

            System.out.println("Field workers loaded successfully.");

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to load fieldworkers.csv", e
            );
        }
    }

    private static BufferedReader getReader(String fileName) {

        InputStream inputStream =
                CsvDataLoader.class.getClassLoader()
                        .getResourceAsStream(fileName);

        if (inputStream == null) {
            throw new IllegalArgumentException(
                    "CSV file not found: " + fileName
            );
        }

        return new BufferedReader(
                new InputStreamReader(
                        inputStream,
                        StandardCharsets.UTF_8
                )
        );
    }
}
