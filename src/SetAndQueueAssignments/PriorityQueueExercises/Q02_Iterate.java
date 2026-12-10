package SetAndQueueAssignments.PriorityQueueExercises;
import java.util.*;
public class Q02_Iterate {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        for (String color : queue) {
            System.out.println(color);
        }
    }
}
