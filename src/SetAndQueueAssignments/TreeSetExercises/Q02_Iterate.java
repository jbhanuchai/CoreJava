package SetAndQueueAssignments.TreeSetExercises;
import java.util.*;
public class Q02_Iterate {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(2, 4, 6, 8, 10));
        for (int number : set) {
            System.out.println(number);
        }
    }
}
