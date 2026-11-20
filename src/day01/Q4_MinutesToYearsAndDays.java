package day01;

public class Q4_MinutesToYearsAndDays {
    public static void main(String[] args){
        long min = 3456789;
        long minInYr = 60*24*365;
        long yrs = min/minInYr;
        long remainingMinutes = min%minInYr;
        long days = remainingMinutes/(60*24);
        System.out.println(min+" minutes is approximately "+yrs+" years and "+days+" days");
    }
}
