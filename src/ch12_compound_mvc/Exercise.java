package ch12_compound_mvc;

/**
 * 练习：待办清单 MVC。controller 忽略空白输入、去掉首尾空格后加入 model；
 * model 变化时 view 自动刷新，render() 返回 "[1] 买菜; [2] 写代码"，没有条目时返回 ""。
 */
public class Exercise {
    public static class App {
        public void input(String text) { throw new UnsupportedOperationException("TODO"); }
        public String render() { throw new UnsupportedOperationException("TODO"); }
    }
}
