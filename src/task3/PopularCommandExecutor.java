package task3;

public final class PopularCommandExecutor {
    private final ConnectionManager manager;
    private final int maxAttempts;

    public PopularCommandExecutor(ConnectionManager manager, int maxAttempts) {
        this.manager = manager;
        this.maxAttempts = maxAttempts;
    }

    public void updatePackages() {
        this.tryExecute("apt update && apt upgrade -y");
    }

    void tryExecute(String command) {
        ConnectionException lastException = null;

        for(int attempt = 1; attempt <= this.maxAttempts; ++attempt) {
            System.out.println("\nПопытка " + attempt + " из " + this.maxAttempts);

            try {
                try (Connection connection = this.manager.getConnection()) {
                    connection.execute(command);
                    System.out.println("Команда выполнена на попытке номер" + attempt);
                }

                return;
            } catch (ConnectionException e) {
                System.out.println("Попытка " + attempt + " провалилась: " + e.getMessage());
                lastException = e;
            }
        }

        throw new ConnectionException("Не удалось выполнить команду после " + this.maxAttempts + " попыток", lastException);
    }
}
