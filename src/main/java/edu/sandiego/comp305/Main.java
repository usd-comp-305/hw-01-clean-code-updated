package edu.sandiego.comp305;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static final String file_path = "src/main/resources/beach_data.csv";
    public static final int SAFE_LIMIT = 1413;
    public static final double MIN_LENGTH = 1.0;

    public static List<String> parseAndFormatCSV(Reader reader) {
        List<String> out = new ArrayList<>();
        try (CSVReader r = new CSVReader(reader)) {
            String[] h = r.readNext();
            if (h == null || h.length < 0) return out;

            String form = "%-42s %-20s %-10s";
            out.add(String.format(form, h[10], h[5], "Open_Status").trim());

            String[] l;
            while ((l = r.readNext()) != null) {
                double length = Double.parseDouble(l[12]);
                if (length > MIN_LENGTH) {
                    String status = Integer.parseInt(l[5]) <= SAFE_LIMIT ? "OPEN" : "CLOSED";
                    out.add(String.format(form, l[10], l[5], status).trim());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return out;
    }

    public static void CSVFileReader(String path) {
        System.out.println("readByCSV\n");
        try (FileReader fr = new FileReader(path)) {
            List<String> linesList = parseAndFormatCSV(fr);
            for (String line : linesList) {
                System.out.println(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        CSVFileReader(file_path);
    }
}