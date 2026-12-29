package ch02_observer;

/**
 * 练习：聊天室。成员加入后能收到别人发的消息（格式 "发送者: 内容"），
 * 自己发的不回给自己；离开后不再收到。
 */
public class Exercise {
    public interface Member {
        String name();
        void receive(String message);
    }

    public static class Room {
        public void join(Member m) { throw new UnsupportedOperationException("TODO"); }
        public void leave(Member m) { throw new UnsupportedOperationException("TODO"); }
        public void send(Member from, String text) { throw new UnsupportedOperationException("TODO"); }
    }
}
