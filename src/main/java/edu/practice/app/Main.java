package edu.practice.app;

import edu.practice.model.Car;
import edu.practice.model.Motorcycle;
import edu.practice.model.Transport;
import edu.practice.model.Truck;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Transport[] fleet = {
                new Car("Toyota"),
                new Truck("MAN"),
                new Motorcycle("Honda")
        };

        printCosts(fleet, 100);
        printCosts(fleet, 0);
        printCosts(fleet, -50);
    }

    // Обробка не знає про конкретні різновиди
    private static void printCosts(Transport[] fleet, double km) {
        System.out.println("--- відстань " + km + " км ---");
        for (Transport t : fleet) {
            System.out.println(String.format(Locale.US, "%s %s -> %.2f",
                    t.getClass().getSimpleName(), t.getName(), t.tripCost(km)));
        }
    }
}