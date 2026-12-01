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
    public static final double MIN_LENGTH = 1.0;

    private static final int BEACH_NAME_COL = 10;
    private static final int ENTEROCOCCUS_COL = 5;
    private static final int LENGTH_COL = 12;
    private static final String ROW_FORMAT = "%-42s %-20s %-10s";

    public static List<String> parseAndFormatCSV(Reader reader) {
        List<String> formattedRows = new ArrayList<>();
        try (CSVReader csvReader = new CSVReader(reader)) {
            String[] headers = csvReader.readNext();
            if (headers == null || headers.length <= LENGTH_COL) {
                return formattedRows;
            }

            formattedRows.add(formatRow(headers[BEACH_NAME_COL], headers[ENTEROCOCCUS_COL], "Open_Status"));

            String[] row;
            while ((row = csvReader.readNext()) != null) {
                if (row.length <= LENGTH_COL) {
                    continue;
                }
                double length = Double.parseDouble(row[LENGTH_COL]);
                if (length > MIN_LENGTH) {
                    int count = Integer.parseInt(row[ENTEROCOCCUS_COL]);
                    String status = count <= SAFE_LIMIT ? "OPEN" : "CLOSED";
                    formattedRows.add(formatRow(row[BEACH_NAME_COL], row[ENTEROCOCCUS_COL], status));
                }
            }
        } catch (IOException | CsvValidationException | NumberFormatException e) {
            e.printStackTrace();
        }
        return formattedRows;
    }

    private static String formatRow(String beachName, String enterococcusCount, String status) {
        return String.format(ROW_FORMAT, beachName, enterococcusCount, status).trim();
    }

    public static void printBeachReport(String filePath) {
        System.out.println("readByCSV\n");
        try (FileReader fileReader = new FileReader(filePath)) {
            List<String> lines = parseAndFormatCSV(fileReader);
            for (String line : lines) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        printBeachReport(FILE_PATH);
    }
}