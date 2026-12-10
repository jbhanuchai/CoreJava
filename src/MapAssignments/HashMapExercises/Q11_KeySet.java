package MapAssignments.HashMapExercises;
import java.util.*;
public class Q11_KeySet {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        System.out.println(map.keySet());
    }
}
