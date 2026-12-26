
public class SortingAlgorithms {

    // Bubble Sort: highest available seats first
    public static void bubbleSort(Room[] rooms) {

        for (int i = 0; i < rooms.length - 1; i++) {

            for (int j = 0; j < rooms.length - i - 1; j++) {

                if (rooms[j].getAvailableSeats()
                    < rooms[j + 1].getAvailableSeats()) {

                    Room temp = rooms[j];
                    rooms[j] = rooms[j + 1];
                    rooms[j + 1] = temp;
                }
            }
        }

        System.out.println("\nBubble Sort Completed.");
    }

    // Selection Sort: lowest room number first
    public static void selectionSort(Room[] rooms) {

        for (int i = 0; i < rooms.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < rooms.length; j++) {

                if (rooms[j].getRoomNumber()
                    < rooms[minIndex].getRoomNumber()) {

                    minIndex = j;
                }
            }

            Room temp = rooms[i];
            rooms[i] = rooms[minIndex];
            rooms[minIndex] = temp;
        }

        System.out.println("\nSelection Sort Completed.");
    }

    // Insertion Sort: lowest occupied seats first
    public static void insertionSort(Room[] rooms) {

        for (int i = 1; i < rooms.length; i++) {

            Room key = rooms[i];
            int j = i - 1;

            while (j >= 0 &&
                rooms[j].getOccupiedSeats() >
                key.getOccupiedSeats()) {

                rooms[j + 1] = rooms[j];
                j--;
            }

            rooms[j + 1] = key;
        }

        System.out.println("\nInsertion Sort Completed.");
    }
}
