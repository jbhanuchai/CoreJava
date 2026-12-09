package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q12_Extract {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        System.out.println(list.subList(0,2));
    }
}
