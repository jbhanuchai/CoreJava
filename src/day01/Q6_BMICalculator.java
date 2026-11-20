package day01;

public class Q6_BMICalculator {
    public static void main(String[] args){
        int wInlb = 452;
        int hIninch = 72;
        double bmi = (wInlb*0.45359237)/((hIninch*0.0254)*(hIninch*0.0254));
        System.out.println(bmi);
    }
}
