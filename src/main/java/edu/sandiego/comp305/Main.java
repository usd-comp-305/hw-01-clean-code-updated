package edu.sandiego.comp305;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static final String f = "src/main/resources/beach_data.csv";

    public static List<String> parseAndFormatCSV(Reader reader) {
        List<String> out = new ArrayList<>();
        try (CSVReader r = new CSVReader(reader)) {

            String[] header = r.readNext();
            if (header == null) return out;


            String format = "%-42s %-20s %-10s\n";
            out.add(String.format(format, header[10], header[5], "Open_Status").trim());

            String[] l;
            while ((l = r.readNext()) != null) {
                
                    String result;
                    if ((Integer.parseInt(l[5]) <= 1413) == true) {
                        result = "OPEN";
                    } else {
                        result = "CLOSED";
                    }

                    out.add(String.format(format, l[10], l[5], result).trim());

                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return out;
    }

    public static void CSVFileReader(String f) {
        System.out.println("readByCSV\n");
        try (FileReader fr = new FileReader(f)) 
        
        {
            List<String> l = parseAndFormatCSV(fr);

            for (String l2 : l) {
                System.out.println(l2);            }
        } catch (Exception e) {
            e.printStackTrace();        }
    }

    public static void main(String[] args) {
        CSVFileReader(f);
    }
}