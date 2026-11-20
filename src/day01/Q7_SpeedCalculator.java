package day01;

public class Q7_SpeedCalculator {
    public static void main(String[] args){
        int distInMeter = 2500;
        int hr = 5;
        int min = 56;
        int sec = 23;
        double speed = (double) distInMeter /((hr*60*60)+(min*60)+sec);
        System.out.println("Your speed in meters/second is "+ speed);
        System.out.println("Your speed in km/h is "+ speed*3.6);
        System.out.println("Your speed in miles/h is "+ (speed*(3600.0/1609)));

    }
}
