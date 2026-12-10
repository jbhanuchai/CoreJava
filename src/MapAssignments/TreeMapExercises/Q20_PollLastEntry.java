package MapAssignments.TreeMapExercises;
import java.util.*;
public class Q20_PollLastEntry {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Red");
        map.put(20, "Green");
        map.put(30, "Blue");
        map.put(40, "Yellow");
        System.out.println(map.pollLastEntry());
        System.out.println(map);
    }
}
