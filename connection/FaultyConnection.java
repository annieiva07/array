package ru.homework.connection;

import java.util.Random;

public class FaultyConnection implements Connection {
    private final Random random = new Random();

    @Override
    public void execute(String command) {
        if (random.nextBoolean()) {
            throw new ConnectionException("Ошибка соединения");
        }
    }

    @Override
    public void close() {
        // ничего не делаем
    }
}