package ch05_singleton;

/**
 * 练习：不用枚举，写一个线程安全的懒加载单例（双重检查锁或静态内部类）。
 * 构造器必须是 private，created() 返回构造器一共执行过几次。
 */
public class Exercise {
    public static class Registry {
        public static int created() { throw new UnsupportedOperationException("TODO"); }
        public static Registry get() { throw new UnsupportedOperationException("TODO"); }
    }
}
