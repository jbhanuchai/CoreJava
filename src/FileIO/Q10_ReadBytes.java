import java.nio.file.*;
import java.util.*;
public class Q10_ReadBytes {
    public static void main(String[] args) throws Exception {
        byte[] data = Files.readAllBytes(Paths.get("sample/input.txt"));
        System.out.println(Arrays.toString(data));
    }
}
