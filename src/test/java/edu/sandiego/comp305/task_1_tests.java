package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class task_1_tests {

    private static final String CSV_PATH = Main.FILE_PATH;

    @Test
    void lowResultIsOpen() throws IOException {
        List<String> lines = getParsedLines();
        String targetLine = findLineFor(lines, "Swami's Park", 290);
        assertTrue(targetLine.endsWith("OPEN"));
    }

    @Test
    void highResultIsClosed() throws IOException {
        List<String> lines = getParsedLines();
        String targetLine = findLineFor(lines, "Border Field State Park", 153858);
        assertTrue(targetLine.endsWith("CLOSED"));
    }

    @Test
    void resultJustBelowThresholdIsOpen() throws IOException {
        List<String> lines = getParsedLines();
        String targetLine = findLineFor(lines, "Mission Bay", 1261);
        assertTrue(targetLine.endsWith("OPEN"));
    }

    @Test
    void resultJustAboveThresholdIsClosed() throws IOException {
        List<String> lines = getParsedLines();
        String targetLine = findLineFor(lines, "San Diego Bay", 1555);
        assertTrue(targetLine.endsWith("CLOSED"));
    }

    @Test
    void beachNameWithCommaIsPrintedWhole() throws IOException {
        List<String> lines = getParsedLines();
        String targetLine = findLineFor(lines, "Dog Beach, O.B.", 738);
        assertTrue(targetLine.endsWith("OPEN"));
    }

    @Test
    void everyRowGetsAStatus() throws IOException {
        List<String> lines = getParsedLines();
        long rowsWithStatus = lines.stream()
                .filter(line -> line.endsWith("OPEN") || line.endsWith("CLOSED"))
                .count();
        assertEquals(70, rowsWithStatus);
    }

    // Helper to read the file
    private List<String> getParsedLines() throws IOException {
        try (FileReader reader = new FileReader(CSV_PATH)) {
            return Main.parseAndFormatCSV(reader);
        }
    }

    // Helper to find a specific row easily
    private String findLineFor(List<String> lines, String beachName, int result) {
        for (String line : lines) {
            if (line.contains(beachName) && line.contains(String.valueOf(result))) {
                return line;
            }
        }
        fail("Could not find line for " + beachName + " with result " + result);
        return "";
    }
}