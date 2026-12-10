package SetAndQueueAssignments.HashSetExercises;
import java.util.*;
public class Q11_RetainCommon {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        HashSet<String> other = new HashSet<>(Arrays.asList("Red", "Yellow"));
        set.retainAll(other);
        System.out.println(set);
    }
}
