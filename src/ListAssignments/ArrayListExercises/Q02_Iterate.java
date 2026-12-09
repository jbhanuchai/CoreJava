package ListAssignments.ArrayListExercises;
import java.util.*;
public class Q02_Iterate {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Red","Green","Blue"));
        for (String color : list) System.out.println(color);
    }
}
