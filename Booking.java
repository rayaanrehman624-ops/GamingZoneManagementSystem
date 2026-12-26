
public class Booking {

    private int bookingId;
    private Customer customer;

    private int[] roomNumbers;
    private int[] seatsAllocated;

    private int totalRooms;

    public Booking(int bookingId, Customer customer,
                   int[] roomNumbers, int[] seatsAllocated,
                   int totalRooms) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.roomNumbers = roomNumbers.clone();
        this.seatsAllocated = seatsAllocated.clone();
        this.totalRooms = totalRooms;
    }

    public int getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int[] getRoomNumbers() {
        return roomNumbers.clone();
    }

    public int[] getSeatsAllocated() {
        return seatsAllocated.clone();
    }

    public int getTotalRooms() {
        return totalRooms;
    }

    public void displayBooking() {

        System.out.println("\nBooking ID: " + bookingId);

        System.out.println(
            "Customer: " + customer.getName()
        );

        System.out.println(
            "Group Size: " + customer.getGroupSize()
        );

        System.out.println("Allocated Rooms:");

        for (int i = 0; i < totalRooms; i++) {

            System.out.println(
                "Room " + roomNumbers[i] +
                " - Seats: " + seatsAllocated[i]
            );
        }

        System.out.println("-------------------------");
    }
}
