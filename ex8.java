import java.util.Arrays;

class ex8 {
    String name;

    Event(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

public class Main {

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] events = {
            new Event("Login"),
            new Event("Logout")
        };

        Event[] result = growQueue(events, 4);

        System.out.println(Arrays.toString(result));
    }
}