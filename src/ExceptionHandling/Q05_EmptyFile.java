package ExceptionHandling;
import java.io.File;
import java.util.Scanner;
public class Q05_EmptyFile {
    static void checkFile(String path) throws Exception {
        try (Scanner sc = new Scanner(new File(path))) {
            if (!sc.hasNextLine())
                throw new Exception("File is empty.");
            while (sc.hasNextLine())
                System.out.println(sc.nextLine());
        }
    }
    public static void main(String[] args) {
        try {
            checkFile("src/ExceptionHandling/empty.txt");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
