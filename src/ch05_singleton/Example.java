package ch05_singleton;

import common.Check;

/** 单例模式：全局只有一个实例。Java 里最省心的写法是枚举。 */
public class Example {
    enum IdGenerator {
        INSTANCE;
        private int last;
        synchronized int next() { return ++last; }
    }

    public static void main(String[] args) {
        Check.eq(1, IdGenerator.INSTANCE.next(), "first id");
        Check.eq(2, IdGenerator.INSTANCE.next(), "state is shared");
    }
}
