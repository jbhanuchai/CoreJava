package SetAndQueueAssignments.HashSetExercises;
import java.util.*;
public class Q04_Clear {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        set.clear();
        System.out.println(set);
    }
}
