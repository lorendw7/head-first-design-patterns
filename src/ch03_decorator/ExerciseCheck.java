package ch03_decorator;

import common.Check;

public class ExerciseCheck {
    public static void main(String[] args) {
        Check.eq("email:x", Exercise.email().send("x"), "base only");
        Check.eq("email:x|sms:x|slack:x",
                Exercise.withSlack(Exercise.withSms(Exercise.email())).send("x"), "two layers");
        Check.eq("email:x|slack:x|slack:x",
                Exercise.withSlack(Exercise.withSlack(Exercise.email())).send("x"), "same layer twice");
    }
}
