import java.io.*;
public class Q06_CompareFiles {
    public static void main(String[] args) throws Exception {
        File first = new File("sample/input.txt");
        File second = new File("sample/other.txt");
        int result = first.compareTo(second);
        System.out.println(result < 0 ? "First path comes before second" : result > 0 ? "First path comes after second" : "Paths are equal");
    }
}
