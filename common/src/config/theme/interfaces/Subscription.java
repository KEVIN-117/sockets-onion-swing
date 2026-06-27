package config.theme.interfaces;

public interface Subscription extends AutoCloseable {
    @Override
    void close(); // Removes the generic throws Exception
}
