package ch08_template_method;

import common.Check;

public class ExerciseCheck {
    public static void main(String[] args) {
        Check.eq("a|b;c|d", Exercise.csv().run("a,b\n\nc,d\n"), "csv skips blank lines");
        Check.eq("a|b", Exercise.tsv().run("a\tb"), "tsv");
    }
}
