package ru.homework.array;

import java.util.Arrays;

// Делаем динамический массив для целых чисел
// Внутри используем обычный массив, который мы расширяем автоматически
// при необходимости

public class DynamicArrayInt implements DynamicArray {
    private int[] data; // внутренний массив
    private int size; // количество элементов (добавленных)
    private static final int default_size = 10; // размер по умолчанию

    // Конструктор по умолчанию
    // создаем дефолтный массив с дефолтным размером

    public DynamicArrayInt() {
        this.data = new int[default_size];
        this.size = 0;
    }

    // Конструктор с указанием начального размера
    // initialSize - начальный размер

    // IllegalArgumentException - это исключение, которое возникает
    // когда мы передаем какому-то методу какой-то недопустимый аргумент
    public DynamicArrayInt(int initialSize) {
        if (initialSize < 0) {
            throw new IllegalArgumentException("Размер не может быть отрицательным");
        }
        this.data = new int[initialSize];
        this.size = 0;
    }

    /**
     * @return количество элементов в массиве
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Проверяет, является ли массив пустым.
     *
     * @return true, если массив пуст, иначе false
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Проверяет, содержит ли массив указанный элемент.
     *
     * @param element элемент для проверки
     * @return true, если элемент присутствует в массиве, иначе false
     */
    @Override
    public boolean contains(int element) {
        return indexOf(element) != -1;
    }

    /**
     * Добавляет указанный элемент в конец массива.
     *
     * @param e элемент для добавления
     * @return true, если элемент был успешно добавлен
     */
    @Override
    public boolean add(int e) {
        // если массив заполнен мы его расширяем
        if (size == data.length) {
            increaseSize();
        }
        data[size++] = e;
        return true;
    }

    // Увеличиваем внутренний массив в два раза чтобы добавлять элементы
    private void increaseSize() {
        int newSize = data.length * 2;
        data = Arrays.copyOf(data, newSize);
    }

    /**
     * Проверяет, содержит ли массив все элементы указанной коллекции.
     *
     * @param c коллекция для проверки
     * @return true, если массив содержит все элементы коллекции, иначе false
     */
    @Override
    public boolean containsAll(DynamicArray c) {
        for (int i = 0; i < c.size(); i++) {
            if (!contains(c.get(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Добавляет все элементы указанной коллекции в конец массива.
     *
     * @param c коллекция элементов для добавления
     * @return true, если массив был изменен как результат операции
     */
    @Override
    public boolean addAll(DynamicArray c) {
        for (int i = 0; i < c.size(); i++) {
            add(c.get(i));
        }
        return c.size() > 0;
    }

    /**
     * Вставляет все элементы указанной коллекции в массив, начиная
     * с указанного индекса.
     *
     * @param index индекс, начиная с которого вставляются элементы
     * @param c коллекция элементов для добавления
     * @return true, если массив был изменен как результат операции
     */
    // IndexOutOfBoundsException - это шибка времени выполнения
    // когда программа пытается обратиться к элементу массива по
    // некорректному индексу

    @Override
    public boolean addAll(int index, DynamicArray c) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        // проверяем нужно ли увеличить размер
        int needNewSize = size + c.size();
        if (needNewSize > data.length) {
            int newSize = Math.max(data.length * 2, needNewSize);
            data = Arrays.copyOf(data, newSize);
        }
        // сдвигаем элементы вправо
        System.arraycopy(data, index, data, index + c.size(), size - index);

        // вставляем новые элементы
        for (int i = 0; i < c.size(); i++) {
            data[index + i] = c.get(i);
        }

        size += c.size();
        return c.size() > 0;
    }

    /**
     * Удаляет из массива все элементы, присутствующие в указанной
     * коллекции.
     *
     * @param c коллекция элементов для удаления
     * @return true, если массив был изменен как результат операции
     */
    @Override
    public boolean removeAll(DynamicArray c) {
        boolean fl = false;
        // идем с конца чтобы не сбивать индексы когда удаляем
        for (int i = size - 1; i >= 0; i--) {
            if (containsInArray(c, data[i])) {
                remove(i);
                fl = true;
            }
        }
        return fl;
    }

    // метод для проверки наличия элемента в другой коллекции
    private boolean containsInArray(DynamicArray c, int element) {
        for (int i = 0; i < c.size(); i++) {
            if (c.get(i) == element) {
                return true;
            }
        }
        return false;
    }

    /**
     * Оставляет в массиве только те элементы, которые присутствуют
     * в указанной коллекции.
     *
     * @param c коллекция элементов для оставления
     * @return true, если массив был изменен как результат операции
     */
    @Override
    public boolean retainAll(DynamicArray c) {
        boolean fl = false;
        // Идем с конца, чтобы не сбивать индексы при удалении
        for (int i = size - 1; i >= 0; i--) {
            if (!containsInArray(c, data[i])) {
                remove(i);
                fl = true;
            }
        }
        return fl;
    }

    /**
     * Удаляет все элементы из массива.
     */
    @Override
    public void clear() {
        Arrays.fill(data, 0, size, 0);
        size = 0;
    }

    /**
     * Возвращает элемент по указанному индексу.
     *
     * @param index индекс элемента
     * @return элемент по указанному индексу
     * @throws IndexOutOfBoundsException если индекс выходит
     * за пределы массива
     */
    @Override
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return data[index];
    }

    /**
     * Заменяет элемент по указанному индексу на новый элемент.
     *
     * @param index индекс элемента для замены
     * @param element новый элемент
     * @return предыдущий элемент по указанному индексу
     * @throws IndexOutOfBoundsException если индекс выходит
     * за пределы массива
     */
    @Override
    public int set(int index, int element) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        int oldValue = data[index];
        data[index] = element;
        return oldValue;
    }

    /**
     * Вставляет элемент в массив по указанному индексу.
     *
     * @param index индекс для вставки элемента
     * @param element элемент для вставки
     * @throws IndexOutOfBoundsException если индекс выходит
     * за пределы массива
     */
    @Override
    public void add(int index, int element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        // расширяем массив
        if (size == data.length) {
            increaseSize();
        }
        // сдвигаем элементы вправо
        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = element;
        size++;
    }

    /**
     * Удаляет элемент по указанному индексу из массива.
     *
     * @param index индекс элемента для удаления
     * @return удаленный элемент
     * @throws IndexOutOfBoundsException если индекс выходит
     * за пределы массива
     */
    @Override
    public int remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        int removedValue = data[index];

        // сдвигаем влево
        System.arraycopy(data, index + 1, data, index, size - index - 1);
        size--;
        return removedValue;
    }

    /**
     * Возвращает индекс первого вхождения указанного элемента в массиве.
     *
     * @param element элемент для поиска
     * @return индекс первого вхождения элемента, или -1,
     * если элемент не найден
     */
    @Override
    public int indexOf(int element) {
        for (int i = 0; i < size; i++) {
            if (data[i] == element) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Возвращает индекс последнего вхождения указанного элемента
     * в массиве.
     *
     * @param element элемент для поиска
     * @return индекс последнего вхождения элемента, или -1,
     * если элемент не найден
     */
    public int lastIndexOf(int element) {
        for (int i = size - 1; i >= 0; i--) {
            if (data[i] == element) {
                return i;
            }
        }
        return -1;
    }

    public String toString() {
        // объект StringBuilder для построения строки
        StringBuilder sb = new StringBuilder("[");

        // проходим по всем элементам
        for (int i = 0; i < size; i++) {
            // добавляем текущий элемент
            sb.append(data[i]);

            if (i < size - 1) {
                sb.append(", ");
            }
        }

        sb.append("]");

        // превращаем StringBuilder в обычную строку
        return sb.toString();
    }
}
