package ru.homework.connection;

public interface Connection extends AutoCloseable {
    void execute(String command);
    void close();
}
