package ru.homework.connection;

import java.util.Random;

public class DefaultConnectionManager implements ConnectionManager {
    private final Random random = new Random();

    @Override
    public Connection getConnection() {
        // 50% возвращаем StableConnection, 50% FaultyConnection
        if (random.nextBoolean()) {
            return new StableConnection();
        } else {
            return new FaultyConnection();
        }
    }
}
