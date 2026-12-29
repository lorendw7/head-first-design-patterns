package ch03_decorator;

/**
 * 练习：通知发送器。基础发送器返回 "email:内容"；
 * 短信装饰者在结果后追加 "|sms:内容"，Slack 装饰者追加 "|slack:内容"。
 */
public class Exercise {
    public interface Notifier { String send(String message); }

    public static Notifier email() { throw new UnsupportedOperationException("TODO"); }
    public static Notifier withSms(Notifier inner) { throw new UnsupportedOperationException("TODO"); }
    public static Notifier withSlack(Notifier inner) { throw new UnsupportedOperationException("TODO"); }
}
