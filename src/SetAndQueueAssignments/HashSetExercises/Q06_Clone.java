package SetAndQueueAssignments.HashSetExercises;
import java.util.*;
public class Q06_Clone {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        HashSet<?> copy = (HashSet<?>) set.clone();
        System.out.println(copy);
    }
}
