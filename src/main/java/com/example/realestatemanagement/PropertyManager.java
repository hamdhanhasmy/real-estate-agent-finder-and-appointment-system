package com.example.realestatemanagement;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PropertyManager {
    private static final String FILE_PATH = "C:/Users/thish/Desktop/property management/Real-Estate-Management/properties.txt";

    public List<Property> getAllProperties() {
        List<Property> properties = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Property property = fromLine(line);
                if (property != null) properties.add(property);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return properties;
    }
    //add property
    public void addProperty(Property property) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(toLine(property));
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //update property
    public void updateProperty(Property updatedProperty) {
        List<Property> all = getAllProperties();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Property p : all) {
                if (p.getId() == updatedProperty.getId()) {
                    writer.write(toLine(updatedProperty));
                } else {
                    writer.write(toLine(p));
                }
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //delete property
    public void deleteProperty(int id) {
        List<Property> all = getAllProperties();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Property p : all) {
                if (p.getId() != id) {
                    writer.write(toLine(p));
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //search
    public Property getPropertyById(int id) {
        for (Property p : getAllProperties()) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public List<Property> search(String location, double minPrice, double maxPrice) {
        List<Property> result = new ArrayList<>();
        for (Property p : getAllProperties()) {
            boolean matches = p.getLocation().toLowerCase().contains(location.toLowerCase()) &&
                    p.getPrice() >= minPrice && p.getPrice() <= maxPrice;
            if (matches) result.add(p);
        }
        return result;
    }
    //Id
    public int getNextId() {
        int maxId = 0;
        for (Property p : getAllProperties()) {
            if (p.getId() > maxId) maxId = p.getId();
        }
        return maxId + 1;
    }
    //print object
    private String toLine(Property p) {
        return p.getId() + "|" + p.getTitle() + "|" + p.getLocation() + "|" + p.getPrice() + "|" + p.getAgentName();
    }
    //object
    private Property fromLine(String line) {
        try {
            String[] parts = line.split("\\|");
            return new Property(
                    Integer.parseInt(parts[0]),
                    parts[1],
                    parts[2],
                    Double.parseDouble(parts[3]),
                    parts[4]

            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
