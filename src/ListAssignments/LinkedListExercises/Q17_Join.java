package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q17_Join {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        list.addAll(Arrays.asList("Yellow","Black"));
        System.out.println(list);
    }
}
