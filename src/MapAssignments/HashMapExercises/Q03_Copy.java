package MapAssignments.HashMapExercises;
import java.util.*;
public class Q03_Copy {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        HashMap<Integer, String> other = new HashMap<>();
        other.putAll(map);
        System.out.println(other);
    }
}
