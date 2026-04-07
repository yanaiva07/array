package task3;

public class StableConnection implements Connection {
    public void execute(String command) {
        System.out.println("StableConnection: Выполним команду '" + command + "'");
    }

    public void close() {
        System.out.println("StableConnection: Соединение закрыто");
    }
}
