
public class Room {

    private int roomNumber;
    private boolean[] seats;

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.seats = new boolean[5];
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    // Count available seats
    public int getAvailableSeats() {
        int count = 0;

        for (boolean seat : seats) {
            if (!seat) {
                count++;
            }
        }

        return count;
    }

    public int getOccupiedSeats() {
        return 5 - getAvailableSeats();
    }

    // Allocate seats in this room
    public int allocateSeats(int people) {
        int allocated = 0;

        for (int i = 0; i < seats.length && allocated < people; i++) {
            if (!seats[i]) {
                seats[i] = true;
                allocated++;
            }
        }

        return allocated;
    }

    // Release seats when booking is undone
    public void releaseSeats(int people) {
        for (int i = seats.length - 1; i >= 0 && people > 0; i--) {
            if (seats[i]) {
                seats[i] = false;
                people--;
            }
        }
    }

    public void displayRoom() {
        System.out.print("Room " + roomNumber + " | ");

        for (int i = 0; i < seats.length; i++) {
            if (seats[i]) {
                System.out.print("[X] ");
            } else {
                System.out.print("[ ] ");
            }
        }

        System.out.println(
            "| Available: " + getAvailableSeats()
        );
    }
}
