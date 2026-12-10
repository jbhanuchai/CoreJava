package MapAssignments.TreeMapExercises;
import java.util.*;
public class Q08_FirstLastEntry {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Red");
        map.put(20, "Green");
        map.put(30, "Blue");
        map.put(40, "Yellow");
        System.out.println(map.firstEntry());
        System.out.println(map.lastEntry());
    }
}
