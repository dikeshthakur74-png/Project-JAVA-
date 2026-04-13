class Flight {
    private final int MAX_SEATS;
    private Passenger[] seats;

    public Flight(int capacity) {
        MAX_SEATS = capacity;
        seats = new Passenger[MAX_SEATS];
        System.out.println("Flight Created with " + MAX_SEATS + " seats.");
    }

    public boolean bookSeat(Passenger p) {

        // Duplicate check
        for (int i = 0; i < MAX_SEATS; i++) {
            if (seats[i] != null && seats[i].getId() == p.getId()) {
                System.out.println("Passenger already booked: " + p.getName());
                return false;
            }
        }

        // Empty seat find
        for (int i = 0; i < MAX_SEATS; i++) {
            if (seats[i] == null) {
                seats[i] = p;
                System.out.println("Passenger " + p.getName() + " booked successfully.");
                return true;
            }
        }

        // Flight full
        System.out.println("Flight Full! Booking failed for Passenger: " + p.getName());
        return false;
    }

    public void displaySeats() {
        System.out.println("\nSeat Status:");

        for (int i = 0; i < MAX_SEATS; i++) {
            if (seats[i] == null) {
                System.out.println("Seat " + (i + 1) + ": Empty");
            } else {
                System.out.println("Seat " + (i + 1) + ": " + seats[i].getName());
            }
        }
    }
}