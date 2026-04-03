package ru.homework.expr;

public sealed interface Expr {
    double evaluate();
    // Константа
    record Constant(double value) implements Expr {
        @Override
        public double evaluate() {
            return value; // для константы метод evaluate просто возвращает ее значение
        }
        @Override
        public String toString() {
            return String.valueOf(value); // превращаем число в строку
        }
    }
    // Отрицание
    record Negate(Expr operand) implements Expr {
        @Override
        public double evaluate() {
            return -operand.evaluate(); // принимает выражение и возвращает его с минусом
        }

        @Override
        public String toString() {
            return "(-" + operand + ")"; // печатаем типо (-5)
        }
    }
    // Возводим в степень
    record Exponent(Expr base, int power) implements Expr {
        @Override
        public double evaluate() {
            return Math.pow(base.evaluate(), power); // возводим в степень
        }
        // base - основание, power - степень
        @Override
        public String toString() {
            return "(" + base + " ^ " + power + ")"; // печатаем типо (2 ^ 3)
        }
    }
    // Сложение
    record Addition(Expr left, Expr right) implements Expr {
        @Override
        public double evaluate() {
            return left.evaluate() + right.evaluate(); // вычисляем оба выражения и складываем
        }

        @Override
        public String toString() {
            return "(" + left + " + " + right + ")";
        }
    }
    // Умножение
    record Multiplication(Expr left, Expr right) implements Expr {
        @Override
        public double evaluate() {
            return left.evaluate() * right.evaluate();
        }

        @Override
        public String toString() {
            return "(" + left + " * " + right + ")";
        }
    }
}
