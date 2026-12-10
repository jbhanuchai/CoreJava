package MapAssignments.HashMapExercises;
import java.util.*;
public class Q04_Clear {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        map.clear();
        System.out.println(map);
    }
}
