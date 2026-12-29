package ch09_iterator_composite;

import java.util.List;

/**
 * 练习：文件系统。目录大小 = 所有子项大小之和；
 * names() 按深度优先、先自己后子项的顺序返回全部名字。
 */
public class Exercise {
    public interface Node {
        long size();
        List<String> names();
    }

    public static Node file(String name, long size) { throw new UnsupportedOperationException("TODO"); }
    public static Node dir(String name, Node... children) { throw new UnsupportedOperationException("TODO"); }
}
