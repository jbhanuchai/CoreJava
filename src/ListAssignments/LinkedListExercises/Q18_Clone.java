package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q18_Clone {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        LinkedList<?> copy = (LinkedList<?>) list.clone();
        System.out.println(copy);
    }
}
