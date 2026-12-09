package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q11_PrintPositions {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        int i = 0;
        for (String color : list) System.out.println(i++ + ": " + color);
    }
}
