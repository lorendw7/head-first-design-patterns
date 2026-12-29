package ch02_observer;

import common.Check;
import java.util.ArrayList;
import java.util.List;

public class ExerciseCheck {
    record User(String name, List<String> inbox) implements Exercise.Member {
        public void receive(String message) { inbox.add(message); }
    }

    public static void main(String[] args) {
        var room = new Exercise.Room();
        var ann = new User("ann", new ArrayList<>());
        var bob = new User("bob", new ArrayList<>());
        room.join(ann);
        room.join(bob);
        room.send(ann, "hi");
        Check.eq(List.of("ann: hi"), bob.inbox(), "others receive");
        Check.eq(List.of(), ann.inbox(), "sender does not receive");
        room.leave(bob);
        room.send(ann, "still there?");
        Check.eq(List.of("ann: hi"), bob.inbox(), "nothing after leaving");
    }
}
