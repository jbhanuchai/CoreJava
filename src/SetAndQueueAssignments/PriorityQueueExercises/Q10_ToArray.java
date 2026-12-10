package SetAndQueueAssignments.PriorityQueueExercises;
import java.util.*;
public class Q10_ToArray {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println(Arrays.toString(queue.toArray(new String[0])));
    }
}
