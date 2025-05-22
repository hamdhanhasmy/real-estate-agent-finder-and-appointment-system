package com.example.filehandler;

import jakarta.servlet.ServletContext;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentFileHandler {
    private static final String DATA_DIR = "/WEB-INF/data/";

    // Read all lines from a file into a List using ServletContext
    public static List<String> readFile(ServletContext context, String fileName) throws IOException {
        List<String> lines = new ArrayList<>();
        String fullPath = context.getRealPath(DATA_DIR + fileName);
        if (fullPath == null) {
            throw new FileNotFoundException("Could not resolve path for " + fileName);
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(fullPath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line.trim());
            }
        }
        return lines;
    }

    // Append a new line to the file using ServletContext
    public static void appendToFile(ServletContext context, String fileName, String data) throws IOException {
        String fullPath = context.getRealPath(DATA_DIR + fileName);
        if (fullPath == null) {
            throw new FileNotFoundException("Could not resolve path for " + fileName);
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fullPath, true))) {
            writer.write(data);
            writer.newLine();
        }
    }

    // Overwrite the file with a list of lines using ServletContext
    public static void writeFile(ServletContext context, String fileName, List<String> lines) throws IOException {
        String fullPath = context.getRealPath(DATA_DIR + fileName);
        if (fullPath == null) {
            throw new FileNotFoundException("Could not resolve path for " + fileName);
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fullPath))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }
}