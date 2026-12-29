package ch12_compound_mvc;

import common.Check;

public class ExerciseCheck {
    public static void main(String[] args) {
        var app = new Exercise.App();
        Check.eq("", app.render(), "empty");
        app.input("  tea ");
        app.input("   ");
        app.input("code");
        Check.eq("[1] tea; [2] code", app.render(), "trimmed, blank ignored");
    }
}
