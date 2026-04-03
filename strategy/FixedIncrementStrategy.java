package ru.homework.strategy;

// Увеличение на фиксированное значение
public class FixedIncrementStrategy implements CapacityStrategy {
    private final int increment;

    public FixedIncrementStrategy(int increment) {
        this.increment = increment;
    }

    @Override
    public int calculateNewCapacity(int currentCapacity, int requiredCapacity) {
        int newCapacity = currentCapacity + increment;
        while (newCapacity < requiredCapacity) {
            newCapacity += increment;
        }
        return newCapacity;
    }
}
