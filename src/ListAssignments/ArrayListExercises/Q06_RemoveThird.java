package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q06_RemoveThird {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        list.remove(2);
        System.out.println(list);
    }
}
