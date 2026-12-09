package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q24_Compare {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        LinkedList<String> other = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        System.out.println(list.equals(other));
    }
}
