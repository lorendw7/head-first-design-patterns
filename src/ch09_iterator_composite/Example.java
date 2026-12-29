package ch09_iterator_composite;

import common.Check;
import java.util.Iterator;
import java.util.List;

/** 迭代器：不暴露内部结构就能遍历。组合：单个对象和对象树用同一接口处理。 */
public class Example {
    static final class Ring implements Iterable<String> {
        private final String[] items;
        Ring(String... items) { this.items = items; }
        public Iterator<String> iterator() { return List.of(items).iterator(); }
    }

    interface Task { int hours(); }
    record Leaf(int hours) implements Task {}
    record Group(List<Task> children) implements Task {
        public int hours() { return children.stream().mapToInt(Task::hours).sum(); }
    }

    public static void main(String[] args) {
        var joined = new StringBuilder();
        for (String s : new Ring("a", "b")) joined.append(s);
        Check.eq("ab", joined.toString(), "iterator works with for-each");
        Check.eq(6, new Group(List.of(new Leaf(1), new Group(List.of(new Leaf(2), new Leaf(3))))).hours(),
                "composite sums the tree");
    }
}
