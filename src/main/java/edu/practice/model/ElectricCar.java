package edu.practice.model;

public class ElectricCar extends Transport {
    public ElectricCar(String name) {
        super(name, 18, 6);   // 18 кВт·год на 100 км по 6 грн
    }

    @Override
    public double tripCost(double km) {
        return energyCost(km);
    }
}