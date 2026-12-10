package SetAndQueueAssignments.HashSetExercises;
import java.util.*;
public class Q05_IsEmpty {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println(set.isEmpty());
        set.clear();
        System.out.println(set.isEmpty());
    }
}
