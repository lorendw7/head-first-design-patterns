package ch07_adapter_facade;

import common.Check;

/** 适配器：把现有接口转成调用方想要的接口。外观：给一组子系统提供简单入口。 */
public class Example {
    interface Celsius { double read(); }
    static final class FahrenheitSensor { double readF() { return 212; } }
    record SensorAdapter(FahrenheitSensor sensor) implements Celsius {
        public double read() { return (sensor.readF() - 32) * 5 / 9; }
    }

    static final class Projector { String on() { return "projector on"; } }
    static final class Speaker { String on() { return "speaker on"; } }
    static final class MeetingRoom {
        private final Projector projector = new Projector();
        private final Speaker speaker = new Speaker();
        String start() { return projector.on() + ", " + speaker.on(); }
    }

    public static void main(String[] args) {
        Check.eq(100.0, new SensorAdapter(new FahrenheitSensor()).read(), "adapter");
        Check.eq("projector on, speaker on", new MeetingRoom().start(), "facade");
    }
}
