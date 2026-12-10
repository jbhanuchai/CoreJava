package SetAndQueueAssignments.TreeSetExercises;
import java.util.*;
public class Q08_Compare {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(2, 4, 6, 8, 10));
        TreeSet<Integer> other = new TreeSet<>(Arrays.asList(10, 8, 6, 4, 2));
        System.out.println(set.equals(other));
    }
}
