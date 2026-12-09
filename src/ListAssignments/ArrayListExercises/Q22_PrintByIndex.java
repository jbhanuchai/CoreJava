package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q22_PrintByIndex {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        for (int i = 0; i < list.size(); i++) System.out.println(i + ": " + list.get(i));
    }
}
