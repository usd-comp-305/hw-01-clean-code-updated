package edu.sandiego.comp305;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static final String FILE_PATH = "src/main/resources/beach_data.csv";
    public static final int SAFE_LIMIT = 1413;

    public static List<String> parseAndFormatCSV(Reader reader) {
        List<String> rows = new ArrayList<>();
        try (CSVReader csvReader = new CSVReader(reader)) {
            String[] headers = csvReader.readNext();
            if (headers == null) {
                return rows;
            }

            String format = "%-42s %-20s %-10s";
            rows.add(String.format(format, headers[10], headers[5], "Open_Status").trim());

            String[] row;
            while ((row = csvReader.readNext()) != null) {
                String status;
                if (Integer.parseInt(row[5]) <= SAFE_LIMIT) {
                    status = "OPEN";
                } else {
                    status = "CLOSED";
                }
                rows.add(String.format(format, row[10], row[5], status).trim());
            }
        } catch (IOException | CsvValidationException e) {
            e.printStackTrace();
        }
        return rows;
    }

    public static List<String> getOpenBeachRows(Reader reader) {
        List<String> openRows = new ArrayList<>();
        for (String line : parseAndFormatCSV(reader)) {
            if (line.endsWith("OPEN")) {
                openRows.add(line);
            }
        }
        return openRows;
    }

    public static void main(String[] args) {
        try (FileReader reader = new FileReader(FILE_PATH)) {
            for (String line : getOpenBeachRows(reader)) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}