package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q21_ReplaceSecond {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        list.set(1,"Yellow");
        System.out.println(list);
    }
}
