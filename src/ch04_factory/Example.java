package ch04_factory;

import common.Check;

/** 工厂方法：父类定流程，子类决定创建哪个对象。抽象工厂：成套创建一族对象。 */
public class Example {
    // 工厂方法
    interface Exporter { String export(String data); }
    abstract static class Report {
        protected abstract Exporter createExporter();
        String publish(String data) { return createExporter().export(data); }
    }
    static final class CsvReport extends Report {
        protected Exporter createExporter() { return d -> "csv(" + d + ")"; }
    }

    // 抽象工厂
    interface Button { String draw(); }
    interface Checkbox { String draw(); }
    interface Theme { Button button(); Checkbox checkbox(); }
    static final class DarkTheme implements Theme {
        public Button button() { return () -> "dark button"; }
        public Checkbox checkbox() { return () -> "dark checkbox"; }
    }

    public static void main(String[] args) {
        Check.eq("csv(a,b)", new CsvReport().publish("a,b"), "factory method");
        Theme theme = new DarkTheme();
        Check.eq("dark button / dark checkbox",
                theme.button().draw() + " / " + theme.checkbox().draw(), "abstract factory");
    }
}
