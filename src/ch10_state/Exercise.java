package ch10_state;

/**
 * 练习：订单状态机 NEW -> PAID -> SHIPPED。NEW 和 PAID 可以取消（变为 CANCELLED）。
 * 其他非法操作抛 IllegalStateException。试着让每个状态是一个对象，Order 里不写 if/switch。
 */
public class Exercise {
    public static class Order {
        public void pay() { throw new UnsupportedOperationException("TODO"); }
        public void ship() { throw new UnsupportedOperationException("TODO"); }
        public void cancel() { throw new UnsupportedOperationException("TODO"); }
        public String status() { throw new UnsupportedOperationException("TODO"); }
    }
}
