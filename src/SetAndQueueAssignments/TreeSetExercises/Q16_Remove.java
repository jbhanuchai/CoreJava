package SetAndQueueAssignments.TreeSetExercises;
import java.util.*;
public class Q16_Remove {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(2, 4, 6, 8, 10));
        set.remove(6);
        System.out.println(set);
    }
}
