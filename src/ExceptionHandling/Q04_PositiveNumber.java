package ExceptionHandling;
import java.io.File;
import java.util.Scanner;
public class Q04_PositiveNumber {
    static void checkFile(String path) throws Exception {
        try (Scanner sc = new Scanner(new File(path))) {
            while (sc.hasNext()) {
                int number = sc.nextInt();
                if (number > 0)
                    throw new Exception("Positive number found: " + number);
            }
            System.out.println("No positive numbers found.");
        }
    }
    public static void main(String[] args) {
        try {
            checkFile("src/ExceptionHandling/numbers.txt");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
