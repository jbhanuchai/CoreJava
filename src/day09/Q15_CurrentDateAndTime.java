package day09;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
public class Q15_CurrentDateAndTime {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.US);
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("h:mm a", Locale.US);
        String date = now.format(dateFormat);
        String time = now.format(timeFormat).toLowerCase(Locale.US);
        System.out.println("Current Date and Time :");
        System.out.println(date);
        System.out.println(time);
    }
}