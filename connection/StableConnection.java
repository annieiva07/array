package ru.homework.connection;

public class StableConnection implements Connection {

    @Override
    public void execute(String command) {
        System.out.println("Выполняется команда: " + command);
        // Стабильное соединение всегда успешно команду
    }

    @Override
    public void close() {
        // Закрываем соединение
    }
}
