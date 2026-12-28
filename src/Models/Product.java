package Models;

import java.io.Serializable;

public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private String category;
    private String skinType;
    private String usageTime;
    private String notes;

    public Product(String id, String name, String category,
                   String skinType, String usageTime, String notes) {

        this.id = id;
        updateDetails(name, category, skinType, usageTime, notes);
    }

    public void updateDetails(String name, String category,
                              String skinType, String usageTime,
                              String notes) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter product name.");
        }

        this.name = name;
        this.category = category;
        this.skinType = skinType;
        this.usageTime = usageTime;
        this.notes = notes;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getSkinType() {
        return skinType;
    }

    public String getUsageTime() {
        return usageTime;
    }

    public String getNotes() {
        return notes;
    }
}