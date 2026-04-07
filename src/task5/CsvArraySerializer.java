package task5;

import task4.DynamicArray;
import task4.DynamicIntArray;

public class CsvArraySerializer implements ArraySerializer {

    @Override
    public String serialize(DynamicArray array) {
        StringBuilder sb = new StringBuilder();
        sb.append("index,value\n");  // заголовок

        for (int i = 0; i < array.size(); i++) {
            sb.append(i).append(",").append(array.get(i));
            if (i < array.size() - 1) {
                sb.append("\n");
            }
        }

        return sb.toString();
    }

    @Override
    public DynamicArray deserialize(String data) {
        DynamicIntArray result = new DynamicIntArray();

        try {
            String[] lines = data.split("\n");
            // Пропускаем заголовок (первая строка)
            for (int i = 1; i < lines.length; i++) {
                if (!lines[i].trim().isEmpty()) {
                    String[] parts = lines[i].split(",");
                    if (parts.length >= 2) {
                        result.add(Integer.parseInt(parts[1].trim()));
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Ошибка парсинга CSV: " + e.getMessage());
        }

        return result;
    }
}