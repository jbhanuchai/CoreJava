package Encapsulation;

class Car {
    private String company_name;
    private String model_name;
    private int year;
    private double mileage;
    public Car(double mileage) {
        this.mileage = mileage;
    }
    public String getCompanyName() {
        return company_name;
    }
    public void setCompanyName(String company_name) {
        this.company_name = company_name;
    }
    public String getModelName() {
        return model_name;
    }
    public void setModelName(String model_name) {
        this.model_name = model_name;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public double getMileage() {
        return mileage;
    }
}
public class Q06_Car {
    public static void main(String[] args) {
        Car car = new Car(25.5);
        car.setCompanyName("Toyota");
        car.setModelName("Camry");
        car.setYear(2024);
        System.out.println("Company: " + car.getCompanyName());
        System.out.println("Model: " + car.getModelName());
        System.out.println("Year: " + car.getYear());
        System.out.println("Mileage: " + car.getMileage());
    }
}
