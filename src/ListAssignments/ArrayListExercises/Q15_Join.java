package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q15_Join {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        list.addAll(Arrays.asList("Yellow","Black"));
        System.out.println(list);
    }
}
