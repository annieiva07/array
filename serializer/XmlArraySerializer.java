package ru.homework.serializer;

import ru.homework.array.DynamicArray;
import ru.homework.array.DynamicArrayInt;

public class XmlArraySerializer implements ArraySerializer {
    @Override
    public String serialize(DynamicArray array) {
        StringBuilder xml = new StringBuilder("<array>");
        for (int i = 0; i < array.size(); i++) {
            xml.append("<item>").append(array.get(i)).append("</item>");
        }
        return xml.append("</array>").toString();
    }

    @Override
    public DynamicArray deserialize(String data) {
        DynamicArray result = new DynamicArrayInt();
        String[] parts = data.split("</?item>");
        for (String part : parts) {
            if (!part.isEmpty() && !part.equals("<array>") && !part.equals("</array>")) {
                result.add(Integer.parseInt(part));
            }
        }
        return result;
    }
}
