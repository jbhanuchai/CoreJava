package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q10_Occurrences {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        list.add("Red");
        System.out.println("First: " + list.indexOf("Red"));
        System.out.println("Last: " + list.lastIndexOf("Red"));
    }
}
