package ch12_compound_mvc;

import common.Check;
import java.util.ArrayList;
import java.util.List;

/** 复合模式 MVC：Model 用观察者通知 View，Controller 是可替换的策略。 */
public class Example {
    static final class Model {
        private final List<Runnable> observers = new ArrayList<>();
        private int count;
        void observe(Runnable r) { observers.add(r); }
        int count() { return count; }
        void increment() { count++; observers.forEach(Runnable::run); }
    }

    static final class View {
        String screen = "count=0";
        View(Model model) { model.observe(() -> screen = "count=" + model.count()); }
    }

    record Controller(Model model) {
        void onClick() { model.increment(); }
    }

    public static void main(String[] args) {
        var model = new Model();
        var view = new View(model);
        new Controller(model).onClick();
        Check.eq("count=1", view.screen, "view follows model");
    }
}
