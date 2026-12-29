package ch11_proxy;

import common.Check;

/** 代理模式：用同接口的替身控制对真实对象的访问。场景：延迟加载大图。 */
public class Example {
    interface Image { String show(); }

    static int loads = 0;

    static final class RealImage implements Image {
        RealImage() { loads++; }
        public String show() { return "pixels"; }
    }

    static final class LazyImage implements Image {
        private Image real;
        public String show() {
            if (real == null) real = new RealImage();
            return real.show();
        }
    }

    public static void main(String[] args) {
        Image image = new LazyImage();
        Check.eq(0, loads, "not loaded yet");
        image.show();
        image.show();
        Check.eq(1, loads, "loaded once");
    }
}
