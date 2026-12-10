package SetAndQueueAssignments.PriorityQueueExercises;
import java.util.*;
public class Q05_Clear {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        queue.clear();
        System.out.println(queue);
    }
}
