package ListAssignments.LinkedListExercises;
import java.util.*;
public class Q02_Iterate {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("Red","Green","Blue"));
        Iterator<String> it = list.iterator();
        while (it.hasNext()) System.out.println(it.next());
    }
}
