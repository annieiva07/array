package ru.homework.strategy;

// Увеличение по золотому сечению (~1.618)
public class GoldenRatioStrategy implements CapacityStrategy {
    private static final double GOLDEN_RATIO = 1.618;

    @Override
    public int calculateNewCapacity(int currentCapacity, int requiredCapacity) {
        int newCapacity = (int) (currentCapacity * GOLDEN_RATIO);
        if (newCapacity == currentCapacity) { // защита от зацикливания
            newCapacity = currentCapacity + 1;
        }
        while (newCapacity < requiredCapacity) {
            newCapacity = (int) (newCapacity * GOLDEN_RATIO);
        }
        return newCapacity;
    }
}