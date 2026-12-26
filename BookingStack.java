
import java.util.ArrayList;

public class BookingStack {

    private ArrayList<Booking> stack;

    public BookingStack() {
        stack = new ArrayList<>();
    }

    // Push booking onto stack
    public void push(Booking booking) {
        stack.add(booking);
    }

    // Remove latest booking
    public Booking pop() {

        if (stack.isEmpty()) {
            return null;
        }

        return stack.remove(stack.size() - 1);
    }

    // View latest booking
    public Booking peek() {

        if (stack.isEmpty()) {
            return null;
        }

        return stack.get(stack.size() - 1);
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public int size() {
        return stack.size();
    }
}
