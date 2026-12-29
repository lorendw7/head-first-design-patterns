package ch04_factory;

import common.Check;

public class ExerciseCheck {
    public static void main(String[] args) {
        Check.eq("deliver by truck: tea", Exercise.road().plan("tea"), "road");
        Check.eq("deliver by ship: cars", Exercise.sea().plan("cars"), "sea");
    }
}
