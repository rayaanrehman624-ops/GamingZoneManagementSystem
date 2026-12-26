
import java.util.LinkedList;
import java.util.Queue;

public class BookingQueue {

    private Queue<Customer> waitingQueue;

    public BookingQueue() {
        waitingQueue = new LinkedList<>();
    }

    // Add customer to queue
    public void enqueue(Customer customer) {
        waitingQueue.add(customer);
    }

    // Remove first customer
    public Customer dequeue() {
        return waitingQueue.poll();
    }

    // View first customer
    public Customer peek() {
        return waitingQueue.peek();
    }

    public boolean isEmpty() {
        return waitingQueue.isEmpty();
    }

    public int size() {
        return waitingQueue.size();
    }

    public void displayQueue() {

        if (waitingQueue.isEmpty()) {
            System.out.println("Waiting queue is empty.");
            return;
        }

        System.out.println("\n----- WAITING QUEUE -----");

        for (Customer customer : waitingQueue) {
            customer.displayCustomer();
        }
    }
}
