package ch03_decorator;

import common.Check;

/** 装饰者模式：用同一接口层层包装，动态叠加行为。场景：文本处理管道。 */
public class Example {
    interface Text { String render(); }

    record Plain(String value) implements Text {
        public String render() { return value; }
    }
    record Bold(Text inner) implements Text {
        public String render() { return "<b>" + inner.render() + "</b>"; }
    }
    record Italic(Text inner) implements Text {
        public String render() { return "<i>" + inner.render() + "</i>"; }
    }

    public static void main(String[] args) {
        Check.eq("<b><i>hi</i></b>", new Bold(new Italic(new Plain("hi"))).render(), "stacked");
        Check.eq("<i><b>hi</b></i>", new Italic(new Bold(new Plain("hi"))).render(), "order matters");
    }
}
