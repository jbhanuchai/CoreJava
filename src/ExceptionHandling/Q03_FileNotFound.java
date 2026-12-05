package ExceptionHandling;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Q03_FileNotFound {
    static void readFile(String path) throws FileNotFoundException {
        try (Scanner sc = new Scanner(new File(path))) {
            while (sc.hasNextLine())
                System.out.println(sc.nextLine());
        }
    }
    public static void main(String[] args) {
        try {
            readFile("src/ExceptionHandling/missing.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}
