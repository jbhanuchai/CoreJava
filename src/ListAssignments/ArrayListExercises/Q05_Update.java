package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q05_Update {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        list.set(0,"Yellow");
        System.out.println(list);
    }
}
