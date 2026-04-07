package task5;

import task4.DynamicArray;
import task4.DynamicIntArray;

public class XmlArraySerializer implements ArraySerializer {

    @Override
    public String serialize(DynamicArray array) {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<array>\n");
        sb.append("  <size>").append(array.size()).append("</size>\n");
        sb.append("  <elements>\n");

        for (int i = 0; i < array.size(); i++) {
            sb.append("    <element index=\"").append(i).append("\">");
            sb.append(array.get(i));
            sb.append("</element>\n");
        }

        sb.append("  </elements>\n");
        sb.append("</array>");
        return sb.toString();
    }

    @Override
    public DynamicArray deserialize(String data) {
        DynamicIntArray result = new DynamicIntArray();

        try {
            // Упрощенный парсинг XML - ищем теги <element>
            String[] lines = data.split("\n");
            for (String line : lines) {
                if (line.contains("<element") && line.contains("</element>")) {
                    // Вытаскиваем число между > и <
                    int start = line.indexOf('>', line.indexOf("element")) + 1;
                    int end = line.indexOf("</element>");
                    if (start > 0 && end > start) {
                        String numStr = line.substring(start, end).trim();
                        result.add(Integer.parseInt(numStr));
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Ошибка парсинга XML: " + e.getMessage());
        }

        return result;
    }
}