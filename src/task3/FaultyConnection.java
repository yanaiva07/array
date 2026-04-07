package task3;

import java.util.Random;

public class FaultyConnection implements Connection {
    private static final Random random = new Random();
    private static final double mistakeProbability = 0.3;

    public void execute(String command) {
        double chance = random.nextDouble();
        if (chance < mistakeProbability) {
            System.out.println("FaultyConnection: Ошибка при выполнении '" + command + "'");
            throw new ConnectionException("Не удалось выполнить команду: " + command);
        } else {
            System.out.println("FaultyConnection: Успешно выполнил команду '" + command + "'");
        }
    }

    public void close() {
        System.out.println("FaultyConnection: Соединение закрыто");
    }
}
