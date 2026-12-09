package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q10_Shuffle {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        Collections.shuffle(list);
        System.out.println(list);
    }
}
