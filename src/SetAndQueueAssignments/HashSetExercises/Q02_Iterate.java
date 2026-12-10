package SetAndQueueAssignments.HashSetExercises;
import java.util.*;
public class Q02_Iterate {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        for (String color : set) {
            System.out.println(color);
        }
    }
}
