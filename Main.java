
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        GamingZone zone = new GamingZone();

        // Fixed: Initialize choice before using it
        int choice = -1;

        System.out.println("\n");
        System.out.println("==========================================");
        System.out.println("       GAMING ZONE MANAGEMENT SYSTEM");
        System.out.println("==========================================");

        do {

            System.out.println("\n");
            System.out.println("============== MAIN MENU ==============");
            System.out.println("1. View All Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View Available Rooms");
            System.out.println("4. View Customer Records");
            System.out.println("5. Search Room");
            System.out.println("6. Search Customer (Linear Search)");
            System.out.println("7. Search Customer (Binary Search)");
            System.out.println("8. Sort Rooms");
            System.out.println("9. View Waiting Queue");
            System.out.println("10. Process Waiting Queue");
            System.out.println("11. View Booking History");
            System.out.println("12. Undo Last Booking");
            System.out.println("13. Display Statistics");
            System.out.println("0. Exit");
            System.out.println("=======================================");
            System.out.print("Enter Your Choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                input.nextLine();
                continue;
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    zone.displayAllRooms();
                    break;

                case 2:
                    System.out.print("Enter Customer Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = input.nextLine();

                    System.out.print("Enter Number of People: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Invalid group size.");
                        input.nextLine();
                        break;
                    }

                    int people = input.nextInt();
                    input.nextLine();

                    zone.bookGroup(name, phone, people);
                    break;

                case 3:
                    zone.displayAvailableRooms();
                    break;

                case 4:
                    zone.displayCustomers();
                    break;

                case 5:
                    System.out.print("Enter Room Number: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Invalid room number.");
                        input.nextLine();
                        break;
                    }

                    int roomNumber = input.nextInt();
                    input.nextLine();

                    zone.searchRoom(roomNumber);
                    break;

                case 6:
                    System.out.print("Enter Customer ID: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Invalid customer ID.");
                        input.nextLine();
                        break;
                    }

                    int linearId = input.nextInt();
                    input.nextLine();

                    zone.searchCustomer(linearId);
                    break;

                case 7:
                    System.out.print("Enter Customer ID: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Invalid customer ID.");
                        input.nextLine();
                        break;
                    }

                    int binaryId = input.nextInt();
                    input.nextLine();

                    zone.binarySearchCustomer(binaryId);
                    break;

                case 8:
                    System.out.println("\n----- SORTING MENU -----");
                    System.out.println("1. Bubble Sort (Availability)");
                    System.out.println("2. Selection Sort (Room Number)");
                    System.out.println("3. Insertion Sort (Occupancy)");
                    System.out.print("Choose Sorting Algorithm: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Invalid choice.");
                        input.nextLine();
                        break;
                    }

                    int sortChoice = input.nextInt();
                    input.nextLine();

                    switch (sortChoice) {

                        case 1:
                            zone.sortByAvailability();
                            break;

                        case 2:
                            zone.sortByRoomNumber();
                            break;

                        case 3:
                            zone.sortByOccupancy();
                            break;

                        default:
                            System.out.println("Invalid sorting choice.");
                    }

                    break;

                case 9:
                    zone.displayWaitingQueue();
                    break;

                case 10:
                    zone.processWaitingQueue();
                    break;

                case 11:
                    zone.displayBookingHistory();
                    break;

                case 12:
                    zone.undoLastBooking();
                    break;

                case 13:
                    zone.displayStatistics();
                    break;

                case 0:
                    System.out.println("\nThank you for using");
                    System.out.println("Gaming Zone Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
