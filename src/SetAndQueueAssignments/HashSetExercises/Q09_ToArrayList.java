package SetAndQueueAssignments.HashSetExercises;
import java.util.*;
public class Q09_ToArrayList {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println(new ArrayList<>(set));
    }
}
