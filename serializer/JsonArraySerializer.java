package ru.homework.serializer;

import ru.homework.array.DynamicArray;
import ru.homework.array.DynamicArrayInt;

public class JsonArraySerializer implements ArraySerializer {
    @Override
    public String serialize(DynamicArray array) {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < array.size(); i++) {
            if (i > 0) json.append(",");
            json.append(array.get(i));
        }
        return json.append("]").toString();
    }

    @Override
    public DynamicArray deserialize(String data) {
        DynamicArray result = new DynamicArrayInt();
        String clean = data.replace("[", "").replace("]", "");
        if (!clean.isEmpty()) {
            for (String s : clean.split(",")) {
                result.add(Integer.parseInt(s.trim()));
            }
        }
        return result;
    }


}
