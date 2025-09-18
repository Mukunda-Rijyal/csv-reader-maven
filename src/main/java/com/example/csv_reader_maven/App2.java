package com.example.csv_reader_maven;

import com.opencsv.CSVReader;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class App2 {
    public static void main(String[] args) {
        List<String[]> rows = new ArrayList<>();

        try (
            Reader reader = new InputStreamReader(App2.class.getResourceAsStream("/data.csv"));
            CSVReader csvReader = new CSVReader(reader)
        ) {
            String[] nextLine;
            boolean firstRow = true;

            while ((nextLine = csvReader.readNext()) != null) {
                if (nextLine.length < 4) {
                    continue;
                }

                // Skip header row
                if (firstRow) {
                    firstRow = false;
                    continue;
                }

                rows.add(nextLine); // store each row
            }

            // Print table header once
            System.out.println("Id Name");

            // 🔹 Use index-based for loop
            for (int i = 0; i < rows.size(); i++) {
                String[] row = rows.get(i);

                String id = row[0].trim();
                String firstName = row[1].trim();
                String middleName = row[2].trim();
                String lastName = row[3].trim();

                String fullName = firstName
                        + (middleName.isEmpty() ? " " : " " + middleName + " ")
                        + lastName;

                System.out.println(id + " " + fullName.trim());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
