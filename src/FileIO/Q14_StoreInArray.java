import java.nio.file.*;
import java.util.*;
public class Q14_StoreInArray {
    public static void main(String[] args) throws Exception {
        String[] lines = Files.readAllLines(Paths.get("sample/input.txt")).toArray(new String[0]);
        System.out.println(Arrays.toString(lines));
    }
}
