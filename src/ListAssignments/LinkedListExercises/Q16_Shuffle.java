package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q16_Shuffle {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        Collections.shuffle(list);
        System.out.println(list);
    }
}
