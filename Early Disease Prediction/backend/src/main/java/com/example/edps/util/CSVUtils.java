
package com.example.edps.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CSVUtils {

    public static class Dataset {
        public final double[][] X;
        public final int[] y;
        public Dataset(double[][] X, int[] y) { this.X = X; this.y = y; }
    }

    public static List<String[]> readCSV(InputStream in, boolean hasHeader) throws IOException {
        List<String[]> rows = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String line;
            boolean skip = hasHeader;
            while ((line = br.readLine()) != null) {
                if (skip) { skip = false; continue; }
                if (line.isBlank()) continue;
                String[] parts = line.split(",");
                rows.add(parts);
            }
        }
        return rows;
    }
}
