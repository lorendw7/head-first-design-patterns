package ch07_adapter_facade;

/**
 * 练习（适配器）：系统只认 PaymentGateway（金额单位：分），
 * 第三方 SDK LegacyPay 只收“元”的字符串，例如 "12.05"。写一个适配器接上它，不许改 LegacyPay。
 */
public class Exercise {
    public interface PaymentGateway { boolean pay(long cents); }

    public static final class LegacyPay {
        public String lastAmount;
        /** 返回 "OK" 表示成功。 */
        public String submit(String yuan) { lastAmount = yuan; return "OK"; }
    }

    public static PaymentGateway adapt(LegacyPay sdk) { throw new UnsupportedOperationException("TODO"); }
}
