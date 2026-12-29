package ch10_state;

import common.Check;

public class ExerciseCheck {
    static boolean rejected(Runnable action) {
        try { action.run(); return false; } catch (IllegalStateException e) { return true; }
    }

    public static void main(String[] args) {
        var order = new Exercise.Order();
        Check.eq("NEW", order.status(), "initial");
        Check.eq(true, rejected(order::ship), "cannot ship before paying");
        order.pay();
        order.ship();
        Check.eq("SHIPPED", order.status(), "happy path");
        Check.eq(true, rejected(order::cancel), "cannot cancel after shipping");
        var other = new Exercise.Order();
        other.cancel();
        Check.eq("CANCELLED", other.status(), "cancel new order");
        Check.eq(true, rejected(other::pay), "cannot pay a cancelled order");
    }
}
