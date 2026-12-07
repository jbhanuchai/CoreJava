import java.io.*;
import java.util.*;
public class Q07_LastModified {
    public static void main(String[] args) throws Exception {
        File file = new File("sample/input.txt");
        System.out.println(new Date(file.lastModified()));
    }
}
