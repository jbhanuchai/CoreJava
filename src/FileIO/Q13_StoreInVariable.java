import java.io.*;
public class Q13_StoreInVariable {
    public static void main(String[] args) throws Exception {
        StringBuilder text = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader("sample/input.txt"))) {
            String line;
            while ((line = br.readLine()) != null) text.append(line).append(System.lineSeparator());
        }
        String content = text.toString();
        System.out.println(content);
    }
}
