package com.puma.honda.model;
import com.puma.honda.annotations.PumaColumn;

public class Puma {
    @PumaColumn("PUMA_ID")
    private String id;
    @PumaColumn("BRAND")
    private String brand;
    @PumaColumn("COLOR")
    private String color;
    @PumaColumn("SIZE")
    private String size;
    @PumaColumn("TYPE")
    private String type;

    public Puma(String id, String brand, String color, String size, String type) {
        this.id = id;
        this.brand = brand;
        this.color = color;
        this.size = size;
        this.type = type;
    }

    public String getColor() { return color; }
    public String getType() { return type; }
    public String toString() {
        return String.join(" | ", id, brand, color, size, type);
    }
}