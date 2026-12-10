package SetAndQueueAssignments.PriorityQueueExercises;
import java.util.*;
public class Q07_Compare {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        PriorityQueue<String> other = new PriorityQueue<>(Arrays.asList("Blue", "Red", "Green"));
        List<String> first = new ArrayList<>(queue);
        List<String> second = new ArrayList<>(other);
        Collections.sort(first);
        Collections.sort(second);
        System.out.println(first.equals(second));
    }
}
