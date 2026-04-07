package task4;

public class GoldenRatioStrategy implements CapacityStrategy {
    private static final double goldenRatio = 1.618;
    @Override
    public int calculateNewCapacity(int currentCapacity, int requiredCapacity) {
        if (requiredCapacity <= currentCapacity) {
            return currentCapacity;
        }
        //Math.ceil - округление вверх,тк емкость должна быть целым числом
        int newCapacity = (int) Math.ceil(currentCapacity * goldenRatio);
        return Math.max(newCapacity, requiredCapacity);
    }
}