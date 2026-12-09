package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q11_Reverse {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        Collections.reverse(list);
        System.out.println(list);
    }
}
