package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q20_IncreaseCapacity {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        list.ensureCapacity(20);
        System.out.println("Requested capacity: 20; size: " + list.size());
    }
}
