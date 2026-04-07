package task3;

public class FaultyConnectionManager implements ConnectionManager {
    public Connection getConnection() {
        System.out.println("FaultyConnectionManager: проблемное соединение");
        return new FaultyConnection();
    }
}