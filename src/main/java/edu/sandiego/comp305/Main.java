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
            int number_closed = 0;


            String[] h = r.readNext();
            if (h == null || h.length < 0) return out;


            String form = "%-42s %-20s %-10s\n";
            out.add(String.format(form, h[10], h[5], "Open_Status").trim());

            String[] l;
            while ((l = r.readNext()) != null) {
                
                    String res;
                    if ((Integer.parseInt(l[5]) <= 1413) == true) {
                        res = "OPEN";
                    } else {
                        res = "CLOSED";
                    }

                    out.add(String.format(form, l[10], l[5], res).trim());

                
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
        String path;
        CSVFileReader(f);
    }
}