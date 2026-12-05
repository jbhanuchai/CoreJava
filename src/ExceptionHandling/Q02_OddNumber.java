package ExceptionHandling;
public class Q02_OddNumber {
    static void checkNumber(int number) throws Exception {
        if (number % 2 != 0)
            throw new Exception("Number is odd: " + number);
        System.out.println("Number is even: " + number);
    }
    public static void main(String[] args) {
        try {
            checkNumber(7);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
