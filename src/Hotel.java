import java.util.ArrayList;

public class Hotel {

    private ArrayList<Room> rooms;
    private ArrayList<Reservation> reservations;

    public Hotel() {
        rooms = new ArrayList<>();
        reservations = new ArrayList<>();
    }

    // Add room
    public void addRoom(Room room) {
        rooms.add(room);
    }

    // Display available rooms
    public void displayAvailableRooms() {

        System.out.println("\n----- Available Rooms -----");

        boolean found = false;

        for (Room room : rooms) {

            if (room.isAvailable()) {

                System.out.println(
                    "Room: " + room.getRoomNumber()
                    + " | Category: " + room.getCategory()
                    + " | Price: Rs. " + room.getPrice()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms are available.");
        }
    }

    // Search rooms
    public void searchRooms(String category) {

        System.out.println("\n----- Search Results -----");

        boolean found = false;

        for (Room room : rooms) {

            if (room.isAvailable()
                    && room.getCategory().equalsIgnoreCase(category)) {

                System.out.println(
                    "Room: " + room.getRoomNumber()
                    + " | Category: " + room.getCategory()
                    + " | Price: Rs. " + room.getPrice()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No rooms available in this category."
            );
        }
    }

    // Book room
    public void bookRoom(
            int roomNumber,
            String name,
            String phone,
            String email,
            int nights) {

        Room selectedRoom = null;

        // Find room
        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                selectedRoom = room;
                break;
            }
        }

        // Room not found
        if (selectedRoom == null) {
            System.out.println("Room not found.");
            return;
        }

        // Room already booked
        if (!selectedRoom.isAvailable()) {
            System.out.println(
                "Sorry! This room is already booked."
            );
            return;
        }

        // Invalid nights
        if (nights <= 0) {
            System.out.println(
                "Number of nights must be greater than 0."
            );
            return;
        }

        // Create customer
        Customer customer =
            new Customer(name, phone, email);

        // Create reservation ID
        int reservationId =
            reservations.size() + 1001;

        // Create reservation
        Reservation reservation =
            new Reservation(
                reservationId,
                customer,
                selectedRoom,
                nights
            );

        // Payment
        boolean paymentSuccessful =
            Payment.makePayment(
                reservation.getTotalAmount()
            );

        if (paymentSuccessful) {

            // Make room unavailable
            selectedRoom.setAvailable(false);

            // Save reservation
            reservations.add(reservation);

            System.out.println(
                "\n===================================="
            );

            System.out.println(
                "         BOOKING CONFIRMED"
            );

            System.out.println(
                "===================================="
            );

            System.out.println(
                "Reservation ID: " + reservationId
            );

            System.out.println(
                "Room Number: " + roomNumber
            );

            System.out.println(
                "Customer: " + name
            );

            System.out.println(
                "Total Amount: Rs. "
                + reservation.getTotalAmount()
            );

            System.out.println(
                "Status: Confirmed"
            );
        }
    }

    // View booking
    public void viewBooking(int reservationId) {

        for (Reservation reservation : reservations) {

            if (reservation.getReservationId()
                    == reservationId) {

                reservation.displayDetails();
                return;
            }
        }

        System.out.println(
            "Reservation not found."
        );
    }

    // Cancel booking
    public void cancelBooking(int reservationId) {

        for (Reservation reservation : reservations) {

            if (reservation.getReservationId()
                    == reservationId) {

                if (reservation.getStatus()
                        .equals("Cancelled")) {

                    System.out.println(
                        "This reservation is already cancelled."
                    );
                    return;
                }

                reservation.cancelReservation();

                System.out.println(
                    "\nReservation cancelled successfully."
                );

                System.out.println(
                    "Room is now available."
                );

                return;
            }
        }

        System.out.println(
            "Reservation not found."
        );
    }
}