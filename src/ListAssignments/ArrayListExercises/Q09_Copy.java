package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q09_Copy {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        ArrayList<String> copy = new ArrayList<>(list);
        System.out.println(copy);
    }
}
