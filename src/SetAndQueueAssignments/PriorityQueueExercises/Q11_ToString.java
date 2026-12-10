package SetAndQueueAssignments.PriorityQueueExercises;
import java.util.*;
public class Q11_ToString {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        String result = queue.toString();
        System.out.println(result);
    }
}
