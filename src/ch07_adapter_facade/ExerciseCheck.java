package ch07_adapter_facade;

import common.Check;

public class ExerciseCheck {
    public static void main(String[] args) {
        var sdk = new Exercise.LegacyPay();
        var gateway = Exercise.adapt(sdk);
        Check.eq(true, gateway.pay(1205), "success is mapped to true");
        Check.eq("12.05", sdk.lastAmount, "1205 cents");
        gateway.pay(7);
        Check.eq("0.07", sdk.lastAmount, "7 cents");
    }
}
