package ru.homework.serializer;

// Factory для выбора сериализатора
public class SerializerFactory {
    public static ArraySerializer forFormat(String format) {
        switch (format.toLowerCase()) {
            case "json": return new JsonArraySerializer();
            case "xml":  return new XmlArraySerializer();
            case "bin":  return new BinaryArraySerializer();
            case "csv":  return new CsvArraySerializer();
            default: throw new IllegalArgumentException("Unsupported: " + format);
        }
    }
}
