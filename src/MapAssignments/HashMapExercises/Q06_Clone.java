package MapAssignments.HashMapExercises;
import java.util.*;
public class Q06_Clone {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Red");
        map.put(2, "Green");
        map.put(3, "Blue");
        HashMap<?, ?> copy = (HashMap<?, ?>) map.clone();
        System.out.println(copy);
    }
}
