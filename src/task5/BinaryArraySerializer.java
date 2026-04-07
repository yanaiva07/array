package task5;

import task4.DynamicArray;
import task4.DynamicIntArray;
import java.util.Base64;

public class BinaryArraySerializer implements ArraySerializer {

    @Override
    public String serialize(DynamicArray array) {
        // Создаем массив байт для хранения данных
        // Формат: [4 байта - размер][по 4 байта на каждый элемент]
        byte[] bytes = new byte[4 + array.size() * 4];

        // Записываем размер (int → 4 байта)
        int size = array.size();
        bytes[0] = (byte) (size >> 24);
        bytes[1] = (byte) (size >> 16);
        bytes[2] = (byte) (size >> 8);
        bytes[3] = (byte) size;

        // Записываем элементы
        for (int i = 0; i < size; i++) {
            int value = array.get(i);
            int pos = 4 + i * 4;
            bytes[pos]     = (byte) (value >> 24);
            bytes[pos + 1] = (byte) (value >> 16);
            bytes[pos + 2] = (byte) (value >> 8);
            bytes[pos + 3] = (byte) value;
        }

        // Конвертируем в Base64 строку для текстового представления
        return Base64.getEncoder().encodeToString(bytes);
    }

    @Override
    public DynamicArray deserialize(String data) {
        DynamicIntArray result = new DynamicIntArray();

        try {
            // Декодируем из Base64
            byte[] bytes = Base64.getDecoder().decode(data);

            // Читаем размер (первые 4 байта)
            int size = ((bytes[0] & 0xFF) << 24) |
                    ((bytes[1] & 0xFF) << 16) |
                    ((bytes[2] & 0xFF) << 8)  |
                    (bytes[3] & 0xFF);

            // Читаем элементы
            for (int i = 0; i < size; i++) {
                int pos = 4 + i * 4;
                int value = ((bytes[pos] & 0xFF) << 24) |
                        ((bytes[pos + 1] & 0xFF) << 16) |
                        ((bytes[pos + 2] & 0xFF) << 8)  |
                        (bytes[pos + 3] & 0xFF);
                result.add(value);
            }
        } catch (Exception e) {
            throw new RuntimeException("Ошибка парсинга бинарных данных: " + e.getMessage());
        }

        return result;
    }
}