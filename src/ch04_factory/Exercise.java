package ch04_factory;

/**
 * 练习（工厂方法）：物流系统。Logistics.plan 的流程固定，返回 "deliver by X: 货物"。
 * 公路物流用 "truck"，海运物流用 "ship"。子类只负责创建交通工具。
 */
public class Exercise {
    public interface Transport { String name(); }

    public abstract static class Logistics {
        protected abstract Transport createTransport();
        public String plan(String cargo) { throw new UnsupportedOperationException("TODO"); }
    }

    public static Logistics road() { throw new UnsupportedOperationException("TODO"); }
    public static Logistics sea() { throw new UnsupportedOperationException("TODO"); }
}
