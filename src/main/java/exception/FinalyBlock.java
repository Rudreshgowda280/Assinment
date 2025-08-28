package exception;

public class FinalyBlock {
    public static void main(String[] args) {

        try {
            System.out.println("Case 1: No Exception");
            int result = 10 / 2;  // valid division
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e);
        } finally {
            System.out.println("Finally block executed in Case 1\n");
        }
    }
}
