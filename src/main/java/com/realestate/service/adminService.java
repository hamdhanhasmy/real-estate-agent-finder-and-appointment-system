package com.realestate.service;

import com.realestate.model.admin;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.stream.Collectors;

public class adminService {
    private static final String DATA_DIR = "D:\\IntelliJ\\REAFAS\\src\\main\\webapp\\WEB-INF\\data";

    public adminService() {
        // Create data directory if it doesn't exist
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize admin data storage", e);
        }
    }

    public admin authenticate(String username, String password) {
        try {
            List<admin> admins = getAllAdmins();
            String hashedPassword = hashPassword(password);

            return admins.stream()
                    .filter(admin -> admin.getUsername().equals(username) &&
                            admin.getPassword().equals(hashedPassword) &&
                            admin.isActive())
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            throw new RuntimeException("Authentication failed", e);
        }
    }

    public void createAdmin(admin admin) {
        try {
            // Hash password before saving
            admin.setPassword(hashPassword(admin.getPassword()));

            // Check if admin ID already exists
            if (getAdminById(admin.getAdminId()) != null) {
                throw new IllegalArgumentException("Admin ID already exists");
            }

            // Save to a new file for this admin
            String fileName = DATA_DIR + "/admin_" + admin.getAdminId() + ".txt";
            String adminData = String.format("%s,%s,%s,%s,%s,%s,%b%n",
                    admin.getAdminId(),
                    admin.getUsername(),
                    admin.getPassword(),
                    admin.getEmail(),
                    admin.getFullName(),
                    admin.getRole(),
                    admin.isActive());

            Files.write(Paths.get(fileName), adminData.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Failed to create admin", e);
        }
    }

    public admin getAdminById(String adminId) {
        try {
            Path adminFile = Paths.get(DATA_DIR, "admin_" + adminId + ".txt");
            if (!Files.exists(adminFile)) {
                return null;
            }
            String line = Files.readString(adminFile).trim();
            return parseAdmin(line);
        } catch (IOException e) {
            throw new RuntimeException("Failed to get admin by ID", e);
        }
    }

    public List<admin> getAllAdmins() {
        List<admin> admins = new ArrayList<>();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(Paths.get(DATA_DIR), "admin_*.txt")) {
            for (Path entry : stream) {
                String line = Files.readString(entry).trim();
                admin a = parseAdmin(line);
                if (a != null) admins.add(a);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to get all admins", e);
        }
        return admins;
    }

    public boolean isUsernameExists(String username) {
        try {
            return getAllAdmins().stream()
                    .anyMatch(admin -> admin.getUsername().equals(username));
        } catch (Exception e) {
            throw new RuntimeException("Failed to check username existence", e);
        }
    }

    public boolean isEmailExists(String email) {
        try {
            return getAllAdmins().stream()
                    .anyMatch(admin -> admin.getEmail().equals(email));
        } catch (Exception e) {
            throw new RuntimeException("Failed to check email existence", e);
        }
    }

    private admin parseAdmin(String line) {
        try {
            String[] parts = line.split(",");
            if (parts.length < 7) return null;

            admin admin = new admin();
            admin.setAdminId(parts[0]);
            admin.setUsername(parts[1]);
            admin.setPassword(parts[2]);
            admin.setEmail(parts[3]);
            admin.setFullName(parts[4]);
            admin.setRole(parts[5]);
            admin.setActive(Boolean.parseBoolean(parts[6]));
            return admin;
        } catch (Exception e) {
            return null;
        }
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();

            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Failed to hash password", e);
        }
    }

    public boolean deleteAdminById(String adminId) {
        try {
            Path adminFile = Paths.get(DATA_DIR, "admin_" + adminId + ".txt");
            if (Files.exists(adminFile)) {
                Files.delete(adminFile);
                return true;
            }
            return false;
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete admin", e);
        }
    }

    public void updateAdmin(admin updatedAdmin) {
        try {
            Path adminFile = Paths.get(DATA_DIR, "admin_" + updatedAdmin.getAdminId() + ".txt");
            if (!Files.exists(adminFile)) {
                throw new RuntimeException("Admin not found");
            }

            // Hash password if it is changed
            admin existingAdmin = getAdminById(updatedAdmin.getAdminId());
            if (existingAdmin != null && !updatedAdmin.getPassword().equals(existingAdmin.getPassword())) {
                updatedAdmin.setPassword(hashPassword(updatedAdmin.getPassword()));
            }

            String adminData = String.format("%s,%s,%s,%s,%s,%s,%b%n",
                    updatedAdmin.getAdminId(),
                    updatedAdmin.getUsername(),
                    updatedAdmin.getPassword(),
                    updatedAdmin.getEmail(),
                    updatedAdmin.getFullName(),
                    updatedAdmin.getRole(),
                    updatedAdmin.isActive());

            Files.write(adminFile, adminData.getBytes(), StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Failed to update admin", e);
        }
    }
}