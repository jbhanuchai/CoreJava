package SetAndQueueAssignments.HashSetExercises;
import java.util.*;
public class Q07_ToArray {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        String[] array = set.toArray(new String[0]);
        System.out.println(Arrays.toString(array));
    }
}
