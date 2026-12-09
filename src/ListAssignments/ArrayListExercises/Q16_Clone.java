package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q16_Clone {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        ArrayList<?> copy = (ArrayList<?>) list.clone();
        System.out.println(copy);
    }
}
