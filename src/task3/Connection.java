package task3;

public interface Connection extends AutoCloseable{
    void execute(String var1);
    void close();
}
