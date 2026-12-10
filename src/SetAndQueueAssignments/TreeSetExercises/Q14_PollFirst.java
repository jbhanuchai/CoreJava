package SetAndQueueAssignments.TreeSetExercises;
import java.util.*;
public class Q14_PollFirst {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(2, 4, 6, 8, 10));
        System.out.println(set.pollFirst());
        System.out.println(set);
    }
}
