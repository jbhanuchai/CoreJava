package SetAndQueueAssignments.TreeSetExercises;
import java.util.*;
public class Q06_Clone {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(2, 4, 6, 8, 10));
        TreeSet<?> copy = (TreeSet<?>) set.clone();
        System.out.println(copy);
    }
}
