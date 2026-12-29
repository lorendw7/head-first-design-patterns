package ch08_template_method;

/**
 * 练习：数据导入器。run 的流程固定：按行切分 -> 丢掉空行 -> 解析每行 -> 用 ";" 连接。
 * CSV 导入器把 "a,b" 解析成 "a|b"；TSV 导入器把制表符换成 "|"。
 */
public class Exercise {
    public abstract static class Importer {
        public final String run(String input) { throw new UnsupportedOperationException("TODO"); }
        protected abstract String parse(String line);
    }

    public static Importer csv() { throw new UnsupportedOperationException("TODO"); }
    public static Importer tsv() { throw new UnsupportedOperationException("TODO"); }
}
