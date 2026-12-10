package SetAndQueueAssignments.HashSetExercises;
import java.util.*;
public class Q01_Append {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        set.add("Yellow");
        System.out.println(set);
    }
}
