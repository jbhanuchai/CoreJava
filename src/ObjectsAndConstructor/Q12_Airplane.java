package ObjectsAndConstructor;
import java.time.LocalDateTime;
class Airplane {
    String flightNumber, destination;
    LocalDateTime departureTime;
    int delayMinutes;
    Airplane(String flightNumber, String destination, LocalDateTime departureTime) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
    }
    void delay(int minutes) {
        if (minutes > 0) delayMinutes += minutes;
        else System.out.println("Invalid delay.");
    }
    void checkStatus() {
        System.out.println("Flight: " + flightNumber + ", Destination: " + destination);
        System.out.println("Scheduled departure: " + departureTime);
        System.out.println("Estimated departure: " + departureTime.plusMinutes(delayMinutes));
        System.out.println(delayMinutes == 0 ? "On time" : "Delayed by " + delayMinutes + " minutes");
    }
}
public class Q12_Airplane {
    public static void main(String[] args) {
        Airplane flight = new Airplane("AI101", "New York", LocalDateTime.of(2027, 1, 1, 10, 0));
        flight.checkStatus();
        flight.delay(45);
        flight.checkStatus();
    }
}
