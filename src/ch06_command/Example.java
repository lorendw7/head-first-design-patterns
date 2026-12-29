package ch06_command;

import common.Check;
import java.util.ArrayDeque;

/** 命令模式：把请求封装成对象，可以排队、记录、撤销。场景：计数器撤销。 */
public class Example {
    interface Command { void execute(); void undo(); }

    static final class Counter { int value; }

    record Add(Counter target, int amount) implements Command {
        public void execute() { target.value += amount; }
        public void undo() { target.value -= amount; }
    }

    public static void main(String[] args) {
        var counter = new Counter();
        var history = new ArrayDeque<Command>();
        for (Command c : new Command[] {new Add(counter, 5), new Add(counter, 3)}) {
            c.execute();
            history.push(c);
        }
        Check.eq(8, counter.value, "executed");
        history.pop().undo();
        Check.eq(5, counter.value, "undone");
    }
}
