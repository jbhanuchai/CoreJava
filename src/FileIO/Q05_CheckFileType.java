import java.io.*;
public class Q05_CheckFileType {
    public static void main(String[] args) throws Exception {
        File file = new File("sample/input.txt");
        if (file.isFile()) System.out.println("File");
        else if (file.isDirectory()) System.out.println("Directory");
        else System.out.println("Not found");
    }
}
