package ch06_command;

/**
 * 练习：迷你文本编辑器。append 追加文字，deleteLast(n) 删掉末尾 n 个字符（n 不超过长度），
 * undo 撤销最近一次操作，没有历史时什么都不做。请用命令对象实现，不要整篇保存快照。
 */
public class Exercise {
    public static class Editor {
        public void append(String text) { throw new UnsupportedOperationException("TODO"); }
        public void deleteLast(int n) { throw new UnsupportedOperationException("TODO"); }
        public void undo() { throw new UnsupportedOperationException("TODO"); }
        public String text() { throw new UnsupportedOperationException("TODO"); }
    }
}
