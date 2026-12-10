package SetAndQueueAssignments.PriorityQueueExercises;
import java.util.*;
public class Q12_MaxPriorityQueue {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        PriorityQueue<String> max = new PriorityQueue<>(Collections.reverseOrder());
        max.addAll(queue);
        while (!max.isEmpty()) {
            System.out.println(max.poll());
        }
    }
}
