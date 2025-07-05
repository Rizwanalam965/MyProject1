package Exception;

public class ThrowException {
    public static void main(String[] args) {
        System.out.println("Main start");
        throw new ArithmeticException("Divided by zero");
    }
}
