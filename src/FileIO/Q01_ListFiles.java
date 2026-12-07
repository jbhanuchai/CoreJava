import java.io.*;
public class Q01_ListFiles {
    public static void main(String[] args) throws Exception {
        File folder = new File("sample");
        for (String name : folder.list()) System.out.println(name);
    }
}
