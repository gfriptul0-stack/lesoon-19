package database;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class UserStore {
    private final Map<Long, User> users = new ConcurrentHashMap<>();
    public final AtomicLong idGenerator = new AtomicLong(1);
}
