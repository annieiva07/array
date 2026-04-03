package ru.homework.array;

public interface DynamicArray {
    // Возвращает количество элементов в массиве.
    int size();

    //Проверяет, является ли массив пустым
    boolean isEmpty();

    // Проверяет, содержит ли массив указанный элемент.
    boolean contains(int element);

    // Добавляет указанный элемент в конец массива.
    boolean add(int e);

    // Проверяет, содержит ли массив все элементы указанной коллекции.
    boolean containsAll(DynamicArray c);

    // Добавляет все элементы указанной коллекции в конец массива.
    boolean addAll(DynamicArray c);

    // Вставляет все элементы указанной коллекции в массив, начиная
    // с указанного индекса.
    boolean addAll(int index, DynamicArray c);

    // Удаляет из массива все элементы, присутствующие в указанной коллекции.
    boolean removeAll(DynamicArray c);

    // Оставляет в массиве только те элементы, которые присутствуют в
    // указанной коллекции.
    boolean retainAll(DynamicArray c);

    // Сортирует элементы массива в естественном порядке.
    default void sort() {
        // Пока пустой
    }

    // Удаляет все элементы из массива.
    void clear();

    // Возвращает элемент по указанному индексу.
    int get(int index);

    // Заменяет элемент по указанному индексу на новый элемент.
    int set(int index, int element);

    // Вставляет элемент в массив по указанному индексу.
    void add(int index, int element);

    // Удаляет элемент по указанному индексу из массива.
    int remove(int index);

    // Возвращает индекс первого вхождения указанного элемента в массиве.
    int indexOf(int element);

    // Возвращает индекс последнего вхождения указанного элемента в массиве.
    int lastIndexOf(int element);
}

