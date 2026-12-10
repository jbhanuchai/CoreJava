package MapAssignments.TreeMapExercises;
import java.util.*;
public class Q09_FirstLastKey {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Red");
        map.put(20, "Green");
        map.put(30, "Blue");
        map.put(40, "Yellow");
        System.out.println(map.firstKey());
        System.out.println(map.lastKey());
    }
}
