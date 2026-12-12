package edu.practice.model;

public class Motorcycle extends Transport {
    public Motorcycle(String name) {
        super(name, 4, 50);
    }

    @Override
    public double tripCost(double km) {
        return energyCost(km);
    }
}