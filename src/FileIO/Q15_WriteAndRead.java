import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
public class Q15_WriteAndRead {
    public static void main(String[] args) throws Exception {
        try (FileWriter writer = new FileWriter("sample/output.txt")) {
            writer.write("Hello Java!\nFile handling practice.\n");
        }
        System.out.println(new String(Files.readAllBytes(Paths.get("sample/output.txt")), StandardCharsets.UTF_8));
    }
}
