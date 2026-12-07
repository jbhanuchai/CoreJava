import java.io.*;
public class Q02_FilterFiles {
    public static void main(String[] args) throws Exception {
        File folder = new File("sample");
        for (String name : folder.list((dir, name) -> name.endsWith(".txt"))) System.out.println(name);
    }
}
