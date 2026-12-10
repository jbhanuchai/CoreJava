package SetAndQueueAssignments.PriorityQueueExercises;
import java.util.*;
public class Q01_CreateQueue {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println(queue);
    }
}
