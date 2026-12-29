package ch09_iterator_composite;

import common.Check;
import java.util.List;

public class ExerciseCheck {
    public static void main(String[] args) {
        var tree = Exercise.dir("root",
                Exercise.file("a", 3),
                Exercise.dir("sub", Exercise.file("b", 4)),
                Exercise.dir("empty"));
        Check.eq(7L, tree.size(), "total size");
        Check.eq(List.of("root", "a", "sub", "b", "empty"), tree.names(), "depth-first names");
    }
}
