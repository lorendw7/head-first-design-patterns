package ch11_proxy;

import common.Check;

public class ExerciseCheck {
    public static void main(String[] args) {
        int[] hits = {0};
        Exercise.Repo real = key -> { hits[0]++; return "v-" + key; };
        var cached = Exercise.caching(real);
        Check.eq("v-a", cached.find("a"), "first read");
        Check.eq("v-a", cached.find("a"), "second read");
        Check.eq(1, hits[0], "underlying repo hit once");
        Check.eq("v-b", Exercise.protecting(real, "admin").find("b"), "admin allowed");
        boolean denied = false;
        try { Exercise.protecting(real, "guest").find("b"); } catch (SecurityException e) { denied = true; }
        Check.eq(true, denied, "guest denied");
    }
}
