package ch11_proxy;

/**
 * 练习：写两个代理。caching 对相同的 key 只查一次底层仓库；
 * protecting 只允许角色 "admin"，否则抛 SecurityException。
 */
public class Exercise {
    public interface Repo { String find(String key); }

    public static Repo caching(Repo real) { throw new UnsupportedOperationException("TODO"); }
    public static Repo protecting(Repo real, String role) { throw new UnsupportedOperationException("TODO"); }
}
