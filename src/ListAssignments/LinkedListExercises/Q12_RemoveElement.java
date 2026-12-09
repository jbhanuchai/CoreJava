package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q12_RemoveElement {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        list.remove("Green");
        System.out.println(list);
    }
}
