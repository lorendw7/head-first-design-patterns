package common;

import java.util.Objects;

/** 零依赖的断言工具，示例和练习检查都用它。 */
public final class Check {
    private Check() {}

    public static void eq(Object expected, Object actual, String what) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(what + " -> expected: " + expected + ", actual: " + actual);
        }
        System.out.println("  ok  " + what);
    }
}
