package SetAndQueueAssignments.HashSetExercises;
import java.util.*;
public class Q10_Compare {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        HashSet<String> other = new HashSet<>(Arrays.asList("Blue", "Red", "Green"));
        System.out.println(set.equals(other));
    }
}
