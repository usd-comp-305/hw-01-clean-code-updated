package edu.sandiego.comp305;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class Main {

    // change this later to constant 
    public static final String f = "src/main/resources/beach_data.csv";

    public static List<String> parseAndFormatCSV(Reader reader) {
        List<String> output = new ArrayList<>();
        try (CSVReader csvr = new CSVReader(reader)) {

            String[] header = csvr.readNext();
            if (header == null) return output;

            String format = "%-42s %-20s %-10s\n";
            String beach_name_header = header[10];
            String result_header = header[5];
            String open_status_header = "Open_Status";
            output.add(String.format(format, beach_name_header, result_header, open_status_header).trim());

            String[] line;
            while ((line = csvr.readNext()) != null) {
                
                    String result;
                    // magic number...have to fix here later
                    if ((Integer.parseInt(line[5]) <= 1413) == true) {
                        result = "OPEN";
                    } else {
                        result = "CLOSED";
                    }

                    output.add(String.format(format, line[10], line[5], result).trim());

                
            }
        } catch (Exception e) {
            System.out.println("error happened here");
        }
        return output;
    }

    public static void CSVFileReader(String path) {
        System.out.println("readByCSV\n");
        try (FileReader fileReader = new FileReader(path)){
            List<String> lineContents = parseAndFormatCSV(fileReader);

            for (String line : lineContents) {
                System.out.println(line);            
            }
        } catch (Exception e) {
            System.out.println("error happened here");
        }
    }

    public static void main(String[] args) {
        // runs it 
        CSVFileReader(f);
    }
}