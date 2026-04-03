package ru.homework.serializer;

import ru.homework.array.DynamicArray;
import ru.homework.array.DynamicArrayInt;

public class CsvArraySerializer implements ArraySerializer {
    @Override
    public String serialize(DynamicArray array) {
        StringBuilder csv = new StringBuilder();
        for (int i = 0; i < array.size(); i++) {
            if (i > 0) csv.append(",");
            csv.append(array.get(i));
        }
        return csv.toString();
    }

    @Override
    public DynamicArray deserialize(String data) {
        DynamicArray result = new DynamicArrayInt();
        for (String s : data.split(",")) {
            if (!s.isEmpty()) {
                result.add(Integer.parseInt(s));
            }
        }
        return result;
    }
}
