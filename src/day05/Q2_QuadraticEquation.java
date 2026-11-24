package day05;

import java.util.Scanner;

public class Q2_QuadraticEquation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter A: ");
        double a = sc.nextDouble();
        System.out.print("Enter B: ");
        double b = sc.nextDouble();
        System.out.print("Enter C: ");
        double c = sc.nextDouble();
        double d = b*b-4*a*c;
        if(a==0){
            System.out.println("Not a quadratic equation");
        }
        else if(d>0){
            double root1 = (-b+Math.sqrt(d))/(2*a);
            double root2 = (-b-Math.sqrt(d))/(2*a);
            System.out.println("The roots are "+root1+" and "+root2);
        }
        else if(d==0){
            double root = -b/(2*a);
            System.out.println("The root is "+root);
        }
        else{
            System.out.println("The equation has no real roots");
        }
    }
}
