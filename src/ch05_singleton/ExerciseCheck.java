package ch05_singleton;

import common.Check;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class ExerciseCheck {
    public static void main(String[] args) throws Exception {
        Exercise.Registry.get(); // 还没实现时，直接抛出 TODO
        try (var pool = Executors.newFixedThreadPool(16)) {
            var tasks = IntStream.range(0, 200)
                    .mapToObj(i -> (java.util.concurrent.Callable<Exercise.Registry>) Exercise.Registry::get)
                    .toList();
            var distinct = pool.invokeAll(tasks).stream().map(f -> f.resultNow()).distinct().count();
            Check.eq(1L, distinct, "one instance across threads");
        }
        Check.eq(1, Exercise.Registry.created(), "constructed once");
        Check.eq(true, Arrays.stream(Exercise.Registry.class.getDeclaredConstructors())
                .allMatch(c -> Modifier.isPrivate(c.getModifiers())), "constructor is private");
    }
}
