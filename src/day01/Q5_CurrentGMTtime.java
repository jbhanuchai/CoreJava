package day01;

public class Q5_CurrentGMTtime {
    public static void main(String[] args){
        int offset = 0;
        long totMilsec = System.currentTimeMillis();
        long totSec = totMilsec/1000;
        long crntSec = totSec%60;
        long totMin = totSec/60;
        long crntMin = totMin%60;
        long totHrs = totMin/60;
        long crntHr = Math.floorMod(totHrs+offset,24);
        System.out.printf("Current time is %02d:%02d:%02d%n",crntHr,crntMin,crntSec);
    }
}
