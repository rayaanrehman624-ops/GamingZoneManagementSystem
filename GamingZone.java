
import java.util.ArrayList;

public class GamingZone {

    private Room[] rooms;

    private ArrayList<Customer> customers;
    private ArrayList<Booking> bookingHistory;

    private BookingQueue waitingQueue;
    private BookingStack bookingStack;

    private int nextCustomerId = 1;
    private int nextBookingId = 1;

    public GamingZone() {

        rooms = new Room[30];

        // Create 30 rooms automatically
        for (int i = 0; i < 30; i++) {
            rooms[i] = new Room(i + 1);
        }

        customers = new ArrayList<>();
        bookingHistory = new ArrayList<>();

        waitingQueue = new BookingQueue();
        bookingStack = new BookingStack();
    }

    // Calculate total available seats
    public int getTotalAvailableSeats() {

        int total = 0;

        for (Room room : rooms) {
            total += room.getAvailableSeats();
        }

        return total;
    }

    // Calculate total occupied seats
    public int getTotalOccupiedSeats() {
        return 150 - getTotalAvailableSeats();
    }

    // Count completely empty rooms
    public int getAvailableRooms() {

        int count = 0;

        for (Room room : rooms) {

            if (room.getOccupiedSeats() == 0) {
                count++;
            }
        }

        return count;
    }

    // Count completely full rooms
    public int getFullRooms() {

        int count = 0;

        for (Room room : rooms) {

            if (room.getAvailableSeats() == 0) {
                count++;
            }
        }

        return count;
    }

    // Register customer
    public Customer registerCustomer(
            String name, String phone, int groupSize) {

        Customer customer = new Customer(
            nextCustomerId++, name, phone, groupSize
        );

        customers.add(customer);

        return customer;
    }

    // Check whether a group can be accommodated
    public boolean canAllocate(int people) {

        return people > 0 &&
               people <= 150 &&
               getTotalAvailableSeats() >= people;
    }

    // Automatic First Fit room allocation
    public Booking allocateRooms(Customer customer) {

        int people = customer.getGroupSize();

        if (!canAllocate(people)) {
            return null;
        }

        int[] roomNumbers = new int[30];
        int[] seatsAllocated = new int[30];

        int roomCount = 0;

        for (Room room : rooms) {

            if (people == 0) {
                break;
            }

            int available = room.getAvailableSeats();

            if (available > 0) {

                int seats = Math.min(available, people);

                int allocated = room.allocateSeats(seats);

                roomNumbers[roomCount] = room.getRoomNumber();
                seatsAllocated[roomCount] = allocated;

                roomCount++;
                people -= allocated;
            }
        }

        Booking booking = new Booking(
            nextBookingId++,
            customer,
            roomNumbers,
            seatsAllocated,
            roomCount
        );

        bookingHistory.add(booking);
        bookingStack.push(booking);

        return booking;
    }

    // Book a group
    public void bookGroup(
            String name, String phone, int groupSize) {

        if (groupSize <= 0 || groupSize > 150) {

            System.out.println("Invalid group size!");
            return;
        }

        Customer customer = registerCustomer(
            name, phone, groupSize
        );

        if (canAllocate(groupSize)) {

            Booking booking = allocateRooms(customer);

            System.out.println("\nBOOKING SUCCESSFUL!");

            booking.displayBooking();

        } else {

            waitingQueue.enqueue(customer);

            System.out.println("\nNO SUFFICIENT SEATS!");

            System.out.println(
                "Customer added to waiting queue."
            );

            System.out.println(
                "Waiting Queue Position: " + waitingQueue.size()
            );
        }
    }

    // Display all rooms
    public void displayAllRooms() {

        System.out.println("\n========== ALL ROOMS ==========");

        for (Room room : rooms) {
            room.displayRoom();
        }
    }

    // Display rooms that have seats
    public void displayAvailableRooms() {

        System.out.println("\n===== ROOMS WITH AVAILABLE SEATS =====");

        boolean found = false;

        for (Room room : rooms) {

            if (room.getAvailableSeats() > 0) {

                room.displayRoom();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No seats available.");
        }
    }

    // Search room
    public void searchRoom(int roomNumber) {

        Room room = SearchingAlgorithms.linearSearchRoom(
            rooms, roomNumber
        );

        if (room != null) {
            System.out.println("\nRoom Found!");
            room.displayRoom();
        } else {
            System.out.println("Room not found!");
        }
    }

    // Search customer using linear search
    public void searchCustomer(int id) {

        Customer customer =
            SearchingAlgorithms.linearSearchCustomer(
                customers, id
            );

        if (customer != null) {
            System.out.println("\nCustomer Found!");
            customer.displayCustomer();
        } else {
            System.out.println("Customer not found!");
        }
    }

    // Search customer using binary search
    public void binarySearchCustomer(int id) {

        Customer customer =
            SearchingAlgorithms.binarySearchCustomer(
                customers, id
            );

        if (customer != null) {
            System.out.println("\nCustomer Found!");
            customer.displayCustomer();
        } else {
            System.out.println("Customer not found!");
        }
    }

    // Display all customers
    public void displayCustomers() {

        System.out.println("\n========== CUSTOMER RECORDS ==========");

        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }

        for (Customer customer : customers) {
            customer.displayCustomer();
        }

        System.out.println("Total Customers: " + customers.size());
    }

    // Display booking history
    public void displayBookingHistory() {

        System.out.println("\n========== BOOKING HISTORY ==========");

        if (bookingHistory.isEmpty()) {
            System.out.println("No booking history available.");
            return;
        }

        for (Booking booking : bookingHistory) {
            booking.displayBooking();
        }
    }

    // Undo latest booking using Stack
    public void undoLastBooking() {

        Booking booking = bookingStack.pop();

        if (booking == null) {

            System.out.println("No booking available to undo.");
            return;
        }

        int[] roomNumbers = booking.getRoomNumbers();
        int[] seatsAllocated = booking.getSeatsAllocated();

        // Release previously occupied seats
        for (int i = 0; i < booking.getTotalRooms(); i++) {

            Room room = SearchingAlgorithms.linearSearchRoom(
                rooms, roomNumbers[i]
            );

            if (room != null) {
                room.releaseSeats(seatsAllocated[i]);
            }
        }

        bookingHistory.remove(booking);

        System.out.println("\nBOOKING UNDONE SUCCESSFULLY!");

        System.out.println(
            "Booking ID: " + booking.getBookingId()
        );

        System.out.println(
            "Customer: " + booking.getCustomer().getName()
        );

        System.out.println("Seats have been released.");
    }

    // Process waiting customers in FIFO order
    public void processWaitingQueue() {

        if (waitingQueue.isEmpty()) {

            System.out.println("Waiting queue is empty.");
            return;
        }

        Customer customer = waitingQueue.peek();

        if (!canAllocate(customer.getGroupSize())) {

            System.out.println(
                "Not enough seats for the first waiting customer."
            );

            System.out.println("FIFO priority is maintained.");
            return;
        }

        waitingQueue.dequeue();

        Booking booking = allocateRooms(customer);

        System.out.println("\nWAITING CUSTOMER ALLOCATED!");

        booking.displayBooking();
    }

    // Sort rooms using Bubble Sort
    public void sortByAvailability() {

        SortingAlgorithms.bubbleSort(rooms);

        displayAllRooms();
    }

    // Sort rooms using Selection Sort
    public void sortByRoomNumber() {

        SortingAlgorithms.selectionSort(rooms);

        displayAllRooms();
    }

    // Sort rooms using Insertion Sort
    public void sortByOccupancy() {

        SortingAlgorithms.insertionSort(rooms);

        displayAllRooms();
    }

    // Display statistics
    public void displayStatistics() {

        System.out.println("\n========== GAMING ZONE STATISTICS ==========");

        System.out.println("Total Rooms: 30");
        System.out.println("Seats Per Room: 5");
        System.out.println("Total Capacity: 150");

        System.out.println(
            "Available Seats: " + getTotalAvailableSeats()
        );

        System.out.println(
            "Occupied Seats: " + getTotalOccupiedSeats()
        );

        System.out.println(
            "Completely Empty Rooms: " + getAvailableRooms()
        );

        System.out.println(
            "Completely Full Rooms: " + getFullRooms()
        );

        System.out.println(
            "Registered Customers: " + customers.size()
        );

        System.out.println(
            "Successful Bookings: " + bookingHistory.size()
        );

        System.out.println(
            "Waiting Customers: " + waitingQueue.size()
        );

        System.out.println(
            "Undo Stack Size: " + bookingStack.size()
        );
    }

    // Display waiting queue
    public void displayWaitingQueue() {
        waitingQueue.displayQueue();
    }
}
