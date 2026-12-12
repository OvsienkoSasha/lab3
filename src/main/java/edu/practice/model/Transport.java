package edu.practice.model;

/**
 * Договір tripCost(km): результат невід'ємний, для km <= 0 дорівнює 0,
 * стан об'єкта не змінюється. Кожен різновид зобов'язаний його дотримуватись.
 */
public abstract class Transport {
    private final String name;
    private final double consumption;   // витрата на 100 км
    private final double unitPrice;     // ціна одиниці пального чи енергії

    protected Transport(String name, double consumption, double unitPrice) {
        this.name = name;
        this.consumption = consumption;
        this.unitPrice = unitPrice;
    }

    public abstract double tripCost(double km);

    // Спільний розрахунок, щоб не дублювати його в різновидах
    protected final double energyCost(double km) {
        return Math.max(km, 0) * consumption / 100 * unitPrice;
    }

    public String getName() {
        return name;
    }
}