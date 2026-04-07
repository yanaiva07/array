package task5;

import task4.DynamicArray;
import task4.DynamicIntArray;

public class JsonArraySerializer implements ArraySerializer {

    @Override
    public String serialize(DynamicArray array) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"type\": \"int-array\",\n");
        sb.append("  \"size\": ").append(array.size()).append(",\n");
        sb.append("  \"elements\": [");

        for (int i = 0; i < array.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(array.get(i));
        }

        sb.append("]\n");
        sb.append("}");
        return sb.toString();
    }

    @Override
    public DynamicArray deserialize(String data) {
        DynamicIntArray result = new DynamicIntArray();


        try {
            //ищем элементы между [ и ]
            int start = data.indexOf('[');
            int end = data.indexOf(']');

            if (start != -1 && end != -1 && end > start) {
                String elementsStr = data.substring(start + 1, end).trim();

                if (!elementsStr.isEmpty()) {
                    String[] elements = elementsStr.split(",\\s*");
                    for (String element : elements) {
                        result.add(Integer.parseInt(element.trim()));
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Ошибка парсинга JSON: " + e.getMessage());
        }

        return result;
    }
}