package ch01_strategy;

/**
 * 练习：导航应用按出行方式估算耗时（分钟，向下取整）。
 * 步行 5 km/h，骑行 15 km/h，驾车 40 km/h。要求换出行方式时不改 Navigator。
 */
public class Exercise {
    public interface Route { int minutes(int km); }

    public static Route walking() { throw new UnsupportedOperationException("TODO"); }
    public static Route cycling() { throw new UnsupportedOperationException("TODO"); }
    public static Route driving() { throw new UnsupportedOperationException("TODO"); }

    public static class Navigator {
        public Navigator(Route route) { throw new UnsupportedOperationException("TODO"); }
        public void setRoute(Route route) { throw new UnsupportedOperationException("TODO"); }
        public int eta(int km) { throw new UnsupportedOperationException("TODO"); }
    }
}
