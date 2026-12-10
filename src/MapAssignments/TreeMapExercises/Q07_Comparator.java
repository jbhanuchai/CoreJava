package MapAssignments.TreeMapExercises;
import java.util.*;
public class Q07_Comparator {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Red");
        map.put(20, "Green");
        map.put(30, "Blue");
        map.put(40, "Yellow");
        TreeMap<Integer, String> sorted = new TreeMap<>(Comparator.reverseOrder());
        sorted.putAll(map);
        System.out.println(sorted);
    }
}
