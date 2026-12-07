import java.io.*;
public class Q03_CheckExists {
    public static void main(String[] args) throws Exception {
        File file = new File("sample/input.txt");
        System.out.println("Exists: " + file.exists());
    }
}
