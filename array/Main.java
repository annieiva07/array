package ru.homework.array;

public class Main {
    public static void main(String[] args) {

        // Тестируем конструкторы и методы
        DynamicArrayInt arr1 = new DynamicArrayInt();
        System.out.println("Пустой массив: " + arr1);
        System.out.println("Размер: " + arr1.size());
        System.out.println("Массив пустой? " + arr1.isEmpty());

        System.out.println();

        DynamicArrayInt arr2 = new DynamicArrayInt(5);
        System.out.println("Массив с размером 5: " + arr2);
        System.out.println("Размер: " + arr2.size());
        System.out.println();

        // Добавление элементов
        System.out.println("Добавление элементов");
        for (int i = 1; i <= 5; i++) {
            arr1.add(i * 10);
            System.out.println("Добавили " + (i * 10) + ": " + arr1);
        }
        System.out.println();

        // Получение элементов по индексу
        System.out.println("Получение элементов по индексу");
        System.out.println("Весь массив: " + arr1);
        System.out.println("Элемент с индексом 0: " + arr1.get(0));
        System.out.println("Элемент с индексом 2: " + arr1.get(2));
        System.out.println();

        // Замена элементов
        System.out.println("Замена элементов");
        System.out.println("До замены: " + arr1);
        int oldValue = arr1.set(1, 25);
        System.out.println("Заменили элемент с индексом 1 (был " + oldValue + ") на 25");
        System.out.println("После замены: " + arr1);
        System.out.println();

        // Вставки в середину
        System.out.println("До вставки: " + arr1);
        arr1.add(2, 35);
        System.out.println("Вставили 35 на позицию 2: " + arr1);
        System.out.println();

        // Ищем элементы
        System.out.println("Ищем элементы");
        System.out.println("Массив: " + arr1);
        System.out.println("Индекс числа 35 (первое вхождение): " + arr1.indexOf(35));

        System.out.println("Индекс числа 10: " + arr1.indexOf(10));
        System.out.println("Индекс числа 999 (нет в массиве): " + arr1.indexOf(999));

        System.out.println("Содержит ли 25? " + arr1.contains(25));
        System.out.println("Содержит ли 100? " + arr1.contains(100));
        System.out.println();

        // Удаление элементов
        System.out.println("Удаление элементов");
        System.out.println("До удаления: " + arr1);
        int removed = arr1.remove(3);
        System.out.println("Удалили элемент с индексом 3 (был " + removed + ")");
        System.out.println("После удаления: " + arr1);

        // Коллекции
        DynamicArrayInt arr3 = new DynamicArrayInt();
        arr3.add(100);
        arr3.add(200);
        arr3.add(300);
        System.out.println("Новый массив arr3: " + arr3);

        // addAll - добавляем все элементы
        arr1.addAll(arr3);
        System.out.println("После addAll(arr3): " + arr1);

        // containsAll - проверяем наличие всех элементов
        DynamicArrayInt checkArr = new DynamicArrayInt();
        checkArr.add(25);
        checkArr.add(35);
        checkArr.add(100);
        System.out.println("Проверяем наличие " + checkArr + ": " + arr1.containsAll(checkArr));

        // removeAll
        System.out.println("Тестируем removeAll");
        DynamicArrayInt removeArr = new DynamicArrayInt();
        removeArr.add(25);
        removeArr.add(100);
        System.out.println("Удаляем элементы " + removeArr);
        System.out.println("До removeAll: " + arr1);
        arr1.removeAll(removeArr);
        System.out.println("После removeAll: " + arr1);
        System.out.println();

        // retainAll
        System.out.println("Тестируем retainAll");
        DynamicArrayInt retainArr = new DynamicArrayInt();
        retainArr.add(10);
        retainArr.add(35);
        retainArr.add(300);
        System.out.println("Оставляем только элементы из " + retainArr);
        System.out.println("До retainAll: " + arr1);
        arr1.retainAll(retainArr);
        System.out.println("После retainAll: " + arr1);
        System.out.println();

        // автоматически расширяем массив
        System.out.println("Расширяем массив");
        DynamicArrayInt smallArr = new DynamicArrayInt(3);
        for (int i = 1; i <= 7; i++) {
            smallArr.add(i * 5);
            System.out.println("Добавили " + (i * 5) + ": " + smallArr);
        }
        System.out.println();

        // lastIndexOf
        System.out.println("Тестируем lastIndexOf");
        DynamicArrayInt dupArr = new DynamicArrayInt();
        dupArr.add(1);
        dupArr.add(2);
        dupArr.add(1);
        dupArr.add(3);
        dupArr.add(1);
        System.out.println("Массив с дубликатами: " + dupArr);
        System.out.println("indexOf(1) - первое вхождение: " + dupArr.indexOf(1));
        System.out.println("lastIndexOf(1) - последнее вхождение: " + dupArr.lastIndexOf(1));
        System.out.println();

        // clear
        System.out.println("Тестируем clear");
        System.out.println("До clear(): " + arr1);
        arr1.clear();
        System.out.println("После clear(): " + arr1);
        System.out.println("Размер после очистки: " + arr1.size());
        System.out.println("Пустой? " + arr1.isEmpty());

    }
}
