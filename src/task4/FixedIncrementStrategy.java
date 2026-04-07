package task4;

public class FixedIncrementStrategy implements CapacityStrategy{
    private final int increment;

    public FixedIncrementStrategy(int increment) {
        if (increment <= 0) {
            throw new IllegalArgumentException("Инкремент должен быть положительным и не равным нулю: " + increment);
        }
        this.increment = increment;
    }

    @Override
    public int calculateNewCapacity(int currentCapacity, int requiredCapacity) {
        if (requiredCapacity <= currentCapacity) {
            return currentCapacity;
        }
        int newCapasity = currentCapacity + increment;
        return Math.max(newCapasity, requiredCapacity);
    }
}
