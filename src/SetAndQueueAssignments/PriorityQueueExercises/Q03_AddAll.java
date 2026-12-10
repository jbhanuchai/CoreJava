package SetAndQueueAssignments.PriorityQueueExercises;
import java.util.*;
public class Q03_AddAll {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        PriorityQueue<String> other = new PriorityQueue<>(Arrays.asList("Yellow", "Black"));
        other.addAll(queue);
        System.out.println(other);
    }
}
