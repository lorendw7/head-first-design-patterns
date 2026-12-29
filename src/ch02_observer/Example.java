package ch02_observer;

import common.Check;
import java.util.ArrayList;
import java.util.List;

/** 观察者模式：一个对象状态变化时通知所有订阅者。场景：股价提醒。 */
public class Example {
    interface Subscriber { void onPrice(int price); }

    static final class Stock {
        private final List<Subscriber> subscribers = new ArrayList<>();
        void subscribe(Subscriber s) { subscribers.add(s); }
        void unsubscribe(Subscriber s) { subscribers.remove(s); }
        void setPrice(int price) { List.copyOf(subscribers).forEach(s -> s.onPrice(price)); }
    }

    public static void main(String[] args) {
        var stock = new Stock();
        var seen = new ArrayList<Integer>();
        Subscriber logger = seen::add;
        stock.subscribe(logger);
        stock.setPrice(100);
        stock.unsubscribe(logger);
        stock.setPrice(120);
        Check.eq(List.of(100), seen, "no updates after unsubscribe");
    }
}
