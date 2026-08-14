import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hotel hotel = new Hotel();

        // Add rooms
        hotel.addRoom(new Room(101, "Standard", 2000));
        hotel.addRoom(new Room(102, "Standard", 2000));
        hotel.addRoom(new Room(201, "Deluxe", 3500));
        hotel.addRoom(new Room(202, "Deluxe", 3500));
        hotel.addRoom(new Room(301, "Suite", 5000));

        // Menu
        System.out.println("====================================");
        System.out.println("      HOTEL RESERVATION SYSTEM");
        System.out.println("====================================");
        System.out.println("1. View Available Rooms");
        System.out.println("2. Search Rooms");
        System.out.println("3. Book Room");
        System.out.println("4. View Booking");
        System.out.println("5. Cancel Booking");
        System.out.println("6. Exit");
        System.out.println("====================================");

        System.out.print("Enter your choice: ");

        String choice = sc.nextLine();

        System.out.println("You entered: " + choice);

        // OPTION 1
        if (choice.equals("1")) {

            hotel.displayAvailableRooms();

        }

        // OPTION 2
        else if (choice.equals("2")) {

            System.out.print("Enter room category: ");

            String category = sc.nextLine();

            hotel.searchRooms(category);

        }

        // OPTION 3
        else if (choice.equals("3")) {

            System.out.println("\n----- Book Room -----");

            System.out.print("Enter room number: ");
            int roomNumber = Integer.parseInt(sc.nextLine());

            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.print("Enter phone number: ");
            String phone = sc.nextLine();

            System.out.print("Enter email: ");
            String email = sc.nextLine();

            System.out.print("Enter number of nights: ");
            int nights = Integer.parseInt(sc.nextLine());

            hotel.bookRoom(
                roomNumber,
                name,
                phone,
                email,
                nights
            );

        }

        // OPTION 4
        else if (choice.equals("4")) {

            System.out.println("View Booking selected.");

        }

        // OPTION 5
        else if (choice.equals("5")) {

            System.out.println("Cancel Booking selected.");

        }

        // OPTION 6
        else if (choice.equals("6")) {

            System.out.println(
                "Thank you for using Hotel Reservation System!"
            );

        }

        else {

            System.out.println("Invalid choice.");

        }

        sc.close();
    }
}