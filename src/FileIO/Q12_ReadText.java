import java.nio.file.*;
import java.nio.charset.StandardCharsets;
public class Q12_ReadText {
    public static void main(String[] args) throws Exception {
        String text = new String(Files.readAllBytes(Paths.get("sample/input.txt")), StandardCharsets.UTF_8);
        System.out.println(text);
    }
}
