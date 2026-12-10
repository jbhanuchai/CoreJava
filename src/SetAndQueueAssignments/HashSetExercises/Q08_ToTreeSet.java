package SetAndQueueAssignments.HashSetExercises;
import java.util.*;
public class Q08_ToTreeSet {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println(new TreeSet<>(set));
    }
}
