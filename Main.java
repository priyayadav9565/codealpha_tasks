import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static class Room {
        int roomNo;
        String type;
        boolean booked;
        String customer;

        Room(int roomNo, String type) {
            this.roomNo = roomNo;
            this.type = type;
            this.booked = false;
            this.customer = "";
        }
    }

    static ArrayList<Room> rooms = new ArrayList<>();

    public static void addRooms() {
        rooms.add(new Room(101, "Single"));
        rooms.add(new Room(102, "Single"));
        rooms.add(new Room(201, "Double"));
        rooms.add(new Room(202, "Double"));
        rooms.add(new Room(301, "Deluxe"));
    }

    public static void menu() {
        System.out.println("\n==============================");
        System.out.println(" HOTEL RESERVATION SYSTEM ");
        System.out.println("==============================");
        System.out.println("1. View Rooms");
        System.out.println("2. Book Room");
        System.out.println("3. Cancel Booking");
        System.out.println("4. View Bookings");
        System.out.println("5. Exit");
        System.out.print("Enter Choice : ");
    }
    public static void viewRooms() {

        System.out.println("\n------ Available Rooms ------");

        for (Room r : rooms) {

            System.out.println("Room No : " + r.roomNo);

            System.out.println("Room Type : " + r.type);

            if (r.booked)
                System.out.println("Status : Booked");
            else
                System.out.println("Status : Available");

            System.out.println("--------------------------");
        }

    }

    public static void bookRoom() {

        System.out.print("Enter Room Number : ");

        int no = sc.nextInt();

        sc.nextLine();

        for (Room r : rooms) {

            if (r.roomNo == no) {

                if (r.booked) {

                    System.out.println("Room Already Booked!");

                } else {

                    System.out.print("Enter Customer Name : ");

                    r.customer = sc.nextLine();

                    r.booked = true;

                    System.out.println("Room Booked Successfully!");

                }

                return;

            }

        }

        System.out.println("Room Not Found!");

    }

    public static void cancelBooking() {

        System.out.print("Enter Room Number : ");

        int no = sc.nextInt();

        for (Room r : rooms) {

            if (r.roomNo == no) {

                if (r.booked) {

                    r.booked = false;

                    r.customer = "";

                    System.out.println("Booking Cancelled Successfully!");

                } else {

                    System.out.println("Room is not booked.");

                }

                return;

            }

        }

        System.out.println("Room Not Found!");

    }
    public static void viewBookings() {

        System.out.println("\n------ Booked Rooms ------");

        boolean found = false;

        for (Room r : rooms) {

            if (r.booked) {

                found = true;

                System.out.println("Room No : " + r.roomNo);
                System.out.println("Room Type : " + r.type);
                System.out.println("Customer : " + r.customer);
                System.out.println("--------------------------");

            }

        }

        if (!found) {

            System.out.println("No Bookings Found!");

        }

    }

    public static void main(String[] args) {

        addRooms();

        while (true) {

            menu();

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelBooking();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice!");

            }

        }

    }

}