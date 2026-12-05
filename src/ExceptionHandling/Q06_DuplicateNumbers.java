package ExceptionHandling;
import java.util.Scanner;
public class Q06_DuplicateNumbers {
    static void checkDuplicates(int[] numbers) throws Exception {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j])
                    throw new Exception("Duplicate number found: " + numbers[i]);
            }
        }
        System.out.println("No duplicates found.");
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter number of integers: ");
            int[] numbers = new int[sc.nextInt()];
            System.out.println("Enter integers:");
            for (int i = 0; i < numbers.length; i++)
                numbers[i] = sc.nextInt();
            checkDuplicates(numbers);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
