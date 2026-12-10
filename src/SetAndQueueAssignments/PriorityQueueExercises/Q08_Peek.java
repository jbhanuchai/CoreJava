package SetAndQueueAssignments.PriorityQueueExercises;
import java.util.*;
public class Q08_Peek {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println(queue.peek());
    }
}
