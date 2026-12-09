package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q13_Compare {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        ArrayList<String> other = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        System.out.println(list.equals(other));
    }
}
