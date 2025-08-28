package exception;

public class TryCatchBlock {
    public static void main(String[] args) {


                int a = 10, b = 0;
                int result;

                try {
                    result = a / b;
                    System.out.println("Result: " + result);
                } catch (ArithmeticException e) {
                    // Handle division by zero
                    System.out.println("Error: Division by zero is not allowed!");
                }

                System.out.println("Program continues after handling exception...");



    }
}
