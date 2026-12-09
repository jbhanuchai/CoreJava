package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q19_TrimCapacity {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        list.ensureCapacity(20);
        list.trimToSize();
        System.out.println("Trimmed capacity to list size: " + list.size());
    }
}
