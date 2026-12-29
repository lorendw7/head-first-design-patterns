package ch08_template_method;

import common.Check;

/** 模板方法：父类固定算法骨架，子类填步骤。场景：生成文档。 */
public class Example {
    abstract static class Document {
        final String build() { return header() + body() + footer(); }
        String header() { return "["; }
        abstract String body();
        String footer() { return "]"; } // 钩子：可以覆盖，也可以不管
    }

    static final class Memo extends Document {
        String body() { return "memo"; }
    }

    public static void main(String[] args) {
        Check.eq("[memo]", new Memo().build(), "fixed skeleton");
    }
}
