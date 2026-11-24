package day05;

import java.util.Scanner;

public class Q7_DaysInMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a m number: ");
        int m = sc.nextInt();
        System.out.print("Input a yr: ");
        int yr = sc.nextInt();
        String mName;
        int d;
        if(m==1){
            mName = "January";
            d = 31;
        }
        else if(m == 2){
            mName = "February";
            if (yr%400==0 || (yr%4==0 && yr%100!=0)) {
                d = 29;
            }
            else{
                d = 28;
            }
        }
        else if(m == 3){
            mName = "March";
            d = 31;
        }
        else if(m == 4){
            mName = "April";
            d = 30;
        }
        else if (m == 5){
            mName = "May";
            d = 31;
        }
        else if(m == 6){
            mName = "June";
            d = 30;
        }
        else if(m == 7){
            mName = "July";
            d = 31;
        }
        else if(m == 8){
            mName = "August";
            d = 31;
        }
        else if(m == 9){
            mName = "September";
            d = 30;
        }
        else if(m == 10){
            mName = "October";
            d = 31;
        }
        else if(m == 11){
            mName = "November";
            d = 30;
        }
        else if(m == 12){
            mName = "December";
            d = 31;
        }
        else{
            System.out.println("Invalid Month number");
            return;
        }
        System.out.println(mName+" "+yr+" has "+d+" days");
    }
}
