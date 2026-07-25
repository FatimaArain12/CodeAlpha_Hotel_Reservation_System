import java.util.Scanner;

public class HotelReservationSystem {

    static boolean room1 = false;
    static boolean room2 = false;
    static boolean room3 = false;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    System.out.print("Enter Room Number (1-3): ");
                    int bookRoom = sc.nextInt();
                    bookRoom(bookRoom);
                    break;

                case 3:
                    System.out.print("Enter Room Number (1-3): ");
                    int cancelRoom = sc.nextInt();
                    cancelBooking(cancelRoom);
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }

    static void viewRooms() {
        System.out.println("\nRoom 1: " + (room1 ? "Booked" : "Available"));
        System.out.println("Room 2: " + (room2 ? "Booked" : "Available"));
        System.out.println("Room 3: " + (room3 ? "Booked" : "Available"));
    }

    static void bookRoom(int room) {

        switch (room) {
            case 1:
                if (!room1) {
                    room1 = true;
                    System.out.println("Room 1 Booked Successfully!");
                } else {
                    System.out.println("Room 1 Already Booked!");
                }
                break;

            case 2:
                if (!room2) {
                    room2 = true;
                    System.out.println("Room 2 Booked Successfully!");
                } else {
                    System.out.println("Room 2 Already Booked!");
                }
                break;

            case 3:
                if (!room3) {
                    room3 = true;
                    System.out.println("Room 3 Booked Successfully!");
                } else {
                    System.out.println("Room 3 Already Booked!");
                }
                break;

            default:
                System.out.println("Invalid Room Number!");
        }
    }

    static void cancelBooking(int room) {

        switch (room) {
            case 1:
                room1 = false;
                System.out.println("Booking Cancelled for Room 1");
                break;

            case 2:
                room2 = false;
                System.out.println("Booking Cancelled for Room 2");
                break;

            case 3:
                room3 = false;
                System.out.println("Booking Cancelled for Room 3");
                break;

            default:
                System.out.println("Invalid Room Number!");
        }
    }
}
