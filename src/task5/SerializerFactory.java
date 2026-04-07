package task5;

public class SerializerFactory {

    public static ArraySerializer forFormat(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("Входные данные не могут быть пустыми");
        }

        String format;

        // Проверяем, является ли входные данные именем файла (содержит точку)
        int lastDotIndex = input.lastIndexOf('.');
        if (lastDotIndex != -1 && lastDotIndex < input.length() - 1) {
            // Это имя файла - берем расширение
            format = input.substring(lastDotIndex + 1).toLowerCase();
        } else {
            // Это просто формат
            format = input.toLowerCase();
        }

        // Выбираем сериализатор по формату
        switch (format) {
            case "json":
                return new JsonArraySerializer();
            case "xml":
                return new XmlArraySerializer();
            case "csv":
                return new CsvArraySerializer();
            case "bin":
            case "dat":
            case "binary":
                return new BinaryArraySerializer();
            default:
                throw new IllegalArgumentException("Неподдерживаемый формат: " + format);
        }
    }
}