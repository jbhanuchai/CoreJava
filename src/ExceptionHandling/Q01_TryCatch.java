package ExceptionHandling;
public class Q01_TryCatch {
    public static void main(String[] args) {
        try {
            throw new Exception("An exception occurred.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
