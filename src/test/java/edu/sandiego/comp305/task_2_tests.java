package edu.sandiego.comp305;

import org.junit.jupiter.api.Test;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class task_2_tests {

    private static final String CSV_PATH = Main.FILE_PATH;

    @Test
    void beachLongerThanAMileIsIncluded() throws IOException {
        List<String> lines = getParsedLines();
        String targetLine = findLineFor(lines, "Border Field State Park", 153858);
        assertNotNull(targetLine);
        assertTrue(targetLine.endsWith("CLOSED") || targetLine.endsWith("OPEN"));
    }

    @Test
    void beachOneMileOrShorterIsExcluded() throws IOException {
        List<String> lines = getParsedLines();
        boolean foundShortBeach = false;
        for (String line : lines) {
            if (line.contains("Swami's Park")) {
                foundShortBeach = true;
                break;
            }
        }
        assertFalse(foundShortBeach, "Beaches with a length of 1.0 mile or less should be excluded.");
    }

    @Test
    void anotherShortBeachIsExcluded() throws IOException {
        List<String> lines = getParsedLines();
        boolean foundShortBeach = false;
        for (String line : lines) {
            if (line.contains("Buccaneer Beach")) {
                foundShortBeach = true;
                break;
            }
        }
        assertFalse(foundShortBeach, "Buccaneer Beach (length 0.11) should be filtered out.");
    }

    @Test
    void anotherLongBeachIsIncluded() throws IOException {
        List<String> lines = getParsedLines();
        String targetLine = findLineFor(lines, "Silver Strand State Beach", 30150);
        assertNotNull(targetLine);
    }

    @Test
    void onlyProcessedLongBeachesCount() throws IOException {
        List<String> lines = getParsedLines();
        long rowsWithStatus = lines.stream()
                .filter(line -> line.endsWith("OPEN") || line.endsWith("CLOSED"))
                .count();
        // Since shorter beaches are filtered out, the total count should be less than 70
        assertTrue(rowsWithStatus < 70, "Total rows should be filtered to only include beaches longer than a mile.");
    }

    private List<String> getParsedLines() throws IOException {
        try (FileReader reader = new FileReader(CSV_PATH)) {
            return Main.parseAndFormatCSV(reader);
        }
    }

    private String findLineFor(List<String> lines, String beachName, int result) {
        for (String line : lines) {
            if (line.contains(beachName) && line.contains(String.valueOf(result))) {
                return line;
            }
        }
        return null;
    }
}