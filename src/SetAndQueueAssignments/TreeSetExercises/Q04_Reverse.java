package SetAndQueueAssignments.TreeSetExercises;
import java.util.*;
public class Q04_Reverse {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(2, 4, 6, 8, 10));
        System.out.println(set.descendingSet());
    }
}
