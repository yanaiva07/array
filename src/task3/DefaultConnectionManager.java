package task3;

import java.util.Random;

public class DefaultConnectionManager implements ConnectionManager {
    private static final Random random = new Random();
    private static final double mistakeProbability = 0.5;

    public Connection getConnection() {
        double chance = random.nextDouble();
        if (chance < mistakeProbability) {
            System.out.println("DefaultConnectionManager: Даю проблемное соединение");
            return new FaultyConnection();
        } else {
            System.out.println("DefaultConnectionManager: Даю стабильное соединение");
            return new StableConnection();
        }
    }
}

