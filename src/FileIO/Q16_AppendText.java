import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
public class Q16_AppendText {
    public static void main(String[] args) throws Exception {
        try (FileWriter writer = new FileWriter("sample/append.txt", true)) {
            writer.write("Appended text.\n");
        }
        System.out.println(new String(Files.readAllBytes(Paths.get("sample/append.txt")), StandardCharsets.UTF_8));
    }
}
