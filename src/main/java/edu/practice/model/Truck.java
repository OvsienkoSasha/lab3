package edu.practice.model;

public class Truck extends Transport {
    private static final double WEAR_PER_KM = 1.0;   // амортизація

    public Truck(String name) {
        super(name, 16, 50);
    }

    @Override
    public double tripCost(double km) {
        return energyCost(km) + Math.max(km, 0) * WEAR_PER_KM;
    }
}