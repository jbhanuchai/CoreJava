package SetAndQueueAssignments.PriorityQueueExercises;
import java.util.*;
public class Q09_Poll {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println(queue.poll());
        System.out.println(queue);
    }
}
