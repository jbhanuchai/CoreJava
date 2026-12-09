package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q01_Append {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        list.add("Yellow");
        System.out.println(list);
    }
}
