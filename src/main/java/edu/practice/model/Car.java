package edu.practice.model;

public class Car extends Transport {
    public Car(String name) {
        super(name, 7, 50);
    }

    @Override
    public double tripCost(double km) {
        return energyCost(km);
    }
}