
import java.util.ArrayList;
import java.util.Comparator;

public class SearchingAlgorithms {

    // Linear Search for room number
    public static Room linearSearchRoom(Room[] rooms, int number) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == number) {
                return room;
            }
        }

        return null;
    }

    // Linear Search for customer ID
    public static Customer linearSearchCustomer(
            ArrayList<Customer> customers, int id) {

        for (Customer customer : customers) {

            if (customer.getCustomerId() == id) {
                return customer;
            }
        }

        return null;
    }

    // Binary Search for customer ID
    public static Customer binarySearchCustomer(
            ArrayList<Customer> customers, int id) {

        // Sort customer records by ID first
        customers.sort(
            Comparator.comparingInt(Customer::getCustomerId)
        );

        int low = 0;
        int high = customers.size() - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int currentId =
                customers.get(mid).getCustomerId();

            if (currentId == id) {
                return customers.get(mid);
            }

            if (currentId < id) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return null;
    }
}
