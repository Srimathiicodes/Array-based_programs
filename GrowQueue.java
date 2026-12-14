import java.util.Arrays;

class Event {

    String name;

    Event(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

public class GrowQueue {

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("Capacity cannot decrease");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] current = {
            new Event("Event1"),
            new Event("Event2"),
            new Event("Event3")
        };

        Event[] result = growQueue(current, 5);

        System.out.println(Arrays.toString(result));
    }
}