import java.io.*;
public class Q09_FileSize {
    public static void main(String[] args) throws Exception {
        long bytes = new File("sample/input.txt").length();
        System.out.println("Bytes: " + bytes);
        System.out.println("KB: " + bytes / 1024.0);
        System.out.println("MB: " + bytes / (1024.0 * 1024));
    }
}
