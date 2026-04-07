package task4;

public class DoublingStrategy implements CapacityStrategy {

    @Override
    public int calculateNewCapacity(int currentCapacity, int requiredCapacity) {
        //если текущей емкости достаточно то оставляем как есть
        if (currentCapacity <= 0 || requiredCapacity <= 0) {
            throw new IllegalArgumentException("Емкость должна быть положительной");
        }
        if (requiredCapacity <= currentCapacity) {
            return currentCapacity;
        }

        //удваиваем текущую емкость
        int newCapacity = currentCapacity * 2;

        return Math.max(newCapacity, requiredCapacity);
    }
}