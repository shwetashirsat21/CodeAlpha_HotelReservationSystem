public class Reservation {

    private int reservationId;
    private Customer customer;
    private Room room;
    private int nights;
    private double totalAmount;
    private String status;

    public Reservation(int reservationId, Customer customer,
                       Room room, int nights) {

        this.reservationId = reservationId;
        this.customer = customer;
        this.room = room;
        this.nights = nights;
        this.totalAmount = room.getPrice() * nights;
        this.status = "Confirmed";
    }

    public int getReservationId() {
        return reservationId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void cancelReservation() {
        status = "Cancelled";
        room.setAvailable(true);
    }

    public void displayDetails() {

        System.out.println("\n----- Booking Details -----");

        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Phone: " + customer.getPhone());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Room: " + room.getRoomNumber());
        System.out.println("Category: " + room.getCategory());
        System.out.println("Nights: " + nights);
        System.out.println("Total Amount: Rs. " + totalAmount);
        System.out.println("Status: " + status);
    }
}
