package SetAndQueueAssignments.TreeSetExercises;
import java.util.*;
public class Q03_AddAll {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(2, 4, 6, 8, 10));
        TreeSet<Integer> other = new TreeSet<>(Arrays.asList(12, 14));
        other.addAll(set);
        System.out.println(other);
    }
}
