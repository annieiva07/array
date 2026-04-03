package ru.homework.serializer;

import ru.homework.array.DynamicArray;

public interface ArraySerializer {
    String serialize(DynamicArray array);
    DynamicArray deserialize(String data);
}
