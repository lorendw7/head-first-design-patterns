package ch10_state;

import common.Check;

/** 状态模式：行为随内部状态改变，状态自己决定下一个状态。场景：播放器按钮。 */
public class Example {
    interface State { State press(); String label(); }

    enum Player implements State {
        PAUSED {
            public State press() { return PLAYING; }
            public String label() { return "paused"; }
        },
        PLAYING {
            public State press() { return PAUSED; }
            public String label() { return "playing"; }
        }
    }

    public static void main(String[] args) {
        State s = Player.PAUSED;
        s = s.press();
        Check.eq("playing", s.label(), "press once");
        Check.eq("paused", s.press().label(), "press twice");
    }
}
