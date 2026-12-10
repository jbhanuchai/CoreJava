package SetAndQueueAssignments.TreeSetExercises;
import java.util.*;
public class Q11_Floor {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(2, 4, 6, 8, 10));
        System.out.println(set.floor(5));
    }
}
