package SetAndQueueAssignments.HashSetExercises;
import java.util.*;
public class Q12_RemoveAll {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        set.removeAll(new HashSet<>(set));
        System.out.println(set);
    }
}
