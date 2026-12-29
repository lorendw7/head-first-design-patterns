package ch06_command;

import common.Check;

public class ExerciseCheck {
    public static void main(String[] args) {
        var e = new Exercise.Editor();
        e.append("hello");
        e.append(" world");
        e.deleteLast(6);
        Check.eq("hello", e.text(), "after delete");
        e.undo();
        Check.eq("hello world", e.text(), "undo delete");
        e.undo();
        e.undo();
        e.undo();
        Check.eq("", e.text(), "undo past the beginning");
    }
}
