package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q08_Sort {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        Collections.sort(list);
        System.out.println(list);
    }
}
