package ch01_strategy;

import common.Check;

public class ExerciseCheck {
    public static void main(String[] args) {
        var nav = new Exercise.Navigator(Exercise.walking());
        Check.eq(120, nav.eta(10), "walking 10 km");
        nav.setRoute(Exercise.cycling());
        Check.eq(40, nav.eta(10), "cycling 10 km");
        nav.setRoute(Exercise.driving());
        Check.eq(15, nav.eta(10), "driving 10 km");
    }
}
