package SetAndQueueAssignments.TreeSetExercises;
import java.util.*;
public class Q09_LessThanSeven {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(2, 4, 6, 8, 10));
        System.out.println(set.headSet(7));
    }
}
