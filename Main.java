public class Main {
    public static void main(String[] args) {

        Flight flight = new Flight(5);

        Passenger p1 = new Passenger("Thanesh", 101);
        Passenger p2 = new Passenger("Ojasvi", 102);
        Passenger p3 = new Passenger("Yana", 103);

        flight.bookSeat(p1);
        flight.bookSeat(p2);

 
        flight.bookSeat(p1);

        flight.bookSeat(new Passenger("Chikoo", 104));
        flight.bookSeat(new Passenger("Yushika", 105));

        flight.bookSeat(p3);

        flight.displaySeats();
    }
}