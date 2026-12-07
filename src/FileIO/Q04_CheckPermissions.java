import java.io.*;
public class Q04_CheckPermissions {
    public static void main(String[] args) throws Exception {
        File file = new File("sample/input.txt");
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());
    }
}
