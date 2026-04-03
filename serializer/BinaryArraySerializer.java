package ru.homework.serializer;

import ru.homework.array.DynamicArray;
import ru.homework.array.DynamicArrayInt;
import java.nio.ByteBuffer;
import java.util.Base64;

public class BinaryArraySerializer implements ArraySerializer {
    @Override
    public String serialize(DynamicArray array) {
        ByteBuffer buffer = ByteBuffer.allocate(array.size() * 4);
        for (int i = 0; i < array.size(); i++) {
            buffer.putInt(array.get(i));
        }
        return Base64.getEncoder().encodeToString(buffer.array());
    }

    @Override
    public DynamicArray deserialize(String data) {
        byte[] bytes = Base64.getDecoder().decode(data);
        ByteBuffer buffer = ByteBuffer.wrap(bytes);
        DynamicArray result = new DynamicArrayInt();
        while (buffer.hasRemaining()) {
            result.add(buffer.getInt());
        }
        return result;
    }
}
