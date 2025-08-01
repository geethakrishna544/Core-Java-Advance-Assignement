package com.puma.honda.model;
import com.puma.honda.annotations.HondaColumn;

public class Honda {
    @HondaColumn("HONDA_ID")
    private String id;
    @HondaColumn("MODEL")
    private String model;
    @HondaColumn("PRICE")
    private double price;
    @HondaColumn("COLOR")
    private String color;
    @HondaColumn("CAR_SEATING_CAPACITY")
    private int seatingCapacity;
    @HondaColumn("TYPE")
    private String type;

    public Honda(String id, String model, double price, String color, int seatingCapacity, String type) {
        this.id = id;
        this.model = model;
        this.price = price;
        this.color = color;
        this.seatingCapacity = seatingCapacity;
        this.type = type;
    }

    public String getColor() { return color; }
    public String getType() { return type; }
    public String toString() {
        return String.join(" | ", id, model, String.valueOf(price), color, String.valueOf(seatingCapacity), type);
    }
}