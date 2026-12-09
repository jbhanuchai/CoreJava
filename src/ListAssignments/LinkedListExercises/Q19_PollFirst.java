package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q19_PollFirst {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        System.out.println("Removed: " + list.pollFirst());
        System.out.println(list);
    }
}
