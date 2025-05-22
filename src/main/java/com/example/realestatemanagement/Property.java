package com.example.realestatemanagement;

public class Property {
    private int id;
    private String title;
    private String location;
    private double price;
    private String agentName;

    public Property(int id, String title, String location, double price, String agentName) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.price = price;
        this.agentName = agentName;
    }

    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getLocation() {
        return location;
    }
    public double getPrice() {
        return price;
    }
    public String getAgentName() {
        return agentName;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    @Override
    public String toString() {

        return id + "|" + title + "|" + location + "|" + price + "|" + agentName;
    }

    public static Property fromString(String line) {
        String[] parts = line.split("\\|");
        return new Property(
                Integer.parseInt(parts[0]),
                parts[1],
                parts[2],
                Double.parseDouble(parts[3]),
                parts[4]
        );
    }
}
