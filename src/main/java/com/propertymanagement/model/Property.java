package com.propertymanagement.model;
import java.util.List;

public class Property {
    private int id;
    private String title;
    private String type;
    private String address;
    private double price;
    private String status; // Active, Pending, Sold
    private String agent;
    private int bedrooms;
    private int bathrooms;
    private int squareFootage;
    private String description;
    private List<String> features; // e.g., Garage, Pool, etc.
    private List<String> images;   // image file names or URLs

    public Property(int id, String title, String type, String address, double price, String status,
                    String agent, int bedrooms, int bathrooms, int squareFootage,
                    String description, List<String> features, List<String> images) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.address = address;
        this.price = price;
        this.status = status;
        this.agent = agent;
        this.bedrooms = bedrooms;
        this.bathrooms = bathrooms;
        this.squareFootage = squareFootage;
        this.description = description;
        this.features = features;
        this.images = images;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAgent() {
        return agent;
    }

    public void setAgent(String agent) {
        this.agent = agent;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

    public int getBathrooms() {
        return bathrooms;
    }

    public void setBathrooms(int bathrooms) {
        this.bathrooms = bathrooms;
    }

    public int getSquareFootage() {
        return squareFootage;
    }

    public void setSquareFootage(int squareFootage) {
        this.squareFootage = squareFootage;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getFeatures() {
        return features;
    }

    public void setFeatures(List<String> features) {
        this.features = features;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    @Override
    public String toString() {
        return "Property{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", type='" + type + '\'' +
                ", address='" + address + '\'' +
                ", price=" + price +
                ", status='" + status + '\'' +
                ", agent='" + agent + '\'' +
                ", bedrooms=" + bedrooms +
                ", bathrooms=" + bathrooms +
                ", squareFootage=" + squareFootage +
                ", description='" + description + '\'' +
                ", features=" + features +
                ", images=" + images +
                '}';
    }

}






