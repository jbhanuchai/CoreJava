package SetAndQueueAssignments.PriorityQueueExercises;
import java.util.*;
public class Q04_Insert {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        queue.offer("Yellow");
        System.out.println(queue);
    }
}
