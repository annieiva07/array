package ru.homework.strategy;

// Удвоение размера (стандартная стратегия ArrayList)
public class DoublingStrategy implements CapacityStrategy {
    @Override
    public int calculateNewCapacity(int currentCapacity, int requiredCapacity) {
        int newCapacity = currentCapacity * 2;
        while (newCapacity < requiredCapacity) {
            newCapacity *= 2;
        }
        return newCapacity;
    }
}
