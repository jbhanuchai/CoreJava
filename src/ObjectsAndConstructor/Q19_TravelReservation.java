package ObjectsAndConstructor;
class TravelReservation {
    String[] flights = {"F101", "F102", "F103"};
    String[] flightCities = {"Dallas", "New York", "Dallas"};
    String[] hotels = {"H101", "H102", "H103"};
    String[] hotelCities = {"Dallas", "New York", "Dallas"};
    boolean[] flightBooked = new boolean[flights.length];
    boolean[] hotelBooked = new boolean[hotels.length];
    void searchFlights(String city) {
        search(city, flights, flightCities, flightBooked);
    }
    void searchHotels(String city) {
        search(city, hotels, hotelCities, hotelBooked);
    }
    void search(String city, String[] ids, String[] cities, boolean[] booked) {
        boolean found = false;
        for (int i = 0; i < ids.length; i++) {
            if (cities[i].equalsIgnoreCase(city) && !booked[i]) {
                System.out.println(ids[i] + " - " + cities[i]);
                found = true;
            }
        }
        if (!found) System.out.println("No available options.");
    }
    void bookReservation(String id) {
        updateReservation(id, true);
    }
    void cancelReservation(String id) {
        updateReservation(id, false);
    }
    void updateReservation(String id, boolean book) {
        if (!update(id, book, flights, flightBooked) && !update(id, book, hotels, hotelBooked)) {
            System.out.println("Reservation option not found.");
        }
    }
    boolean update(String id, boolean book, String[] ids, boolean[] booked) {
        for (int i = 0; i < ids.length; i++) {
            if (ids[i].equals(id)) {
                if (booked[i] == book) System.out.println(book ? "Already booked." : "No active reservation.");
                else {
                    booked[i] = book;
                    System.out.println((book ? "Booked: " : "Cancelled: ") + id);
                }
                return true;
            }
        }
        return false;
    }
}
public class Q19_TravelReservation {
    public static void main(String[] args) {
        TravelReservation travel = new TravelReservation();
        System.out.println("Available flights to Dallas:");
        travel.searchFlights("Dallas");
        System.out.println("Available hotels in Dallas:");
        travel.searchHotels("Dallas");
        travel.bookReservation("F101");
        travel.bookReservation("H101");
        travel.cancelReservation("F101");
        System.out.println("Available flights after cancellation:");
        travel.searchFlights("Dallas");
    }
}
