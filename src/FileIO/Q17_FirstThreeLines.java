import java.io.*;
public class Q17_FirstThreeLines {
    public static void main(String[] args) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader("sample/input.txt"))) {
            for (int i = 0; i < 3; i++) {
                String line = br.readLine();
                if (line == null) break;
                System.out.println(line);
            }
        }
    }
}
