package ch01_strategy;

import common.Check;

/** 策略模式：把会变化的算法抽成接口，运行时可以替换。场景：购物车结算的优惠规则。 */
public class Example {
    interface Discount { int apply(int cents); }

    static final class Cart {
        private Discount discount;
        Cart(Discount discount) { this.discount = discount; }
        void setDiscount(Discount discount) { this.discount = discount; }
        int checkout(int cents) { return discount.apply(cents); }
    }

    public static void main(String[] args) {
        Cart cart = new Cart(c -> c);
        Check.eq(10_000, cart.checkout(10_000), "no discount");
        cart.setDiscount(c -> c * 80 / 100);
        Check.eq(8_000, cart.checkout(10_000), "20% off, swapped at runtime");
    }
}
