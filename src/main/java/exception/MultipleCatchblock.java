package exception;

public class MultipleCatchblock {
    public static void main(String[] args) {


                try {
                    // Example 1: ArithmeticException
                    int num1 = 10;
                    int num2 = 0;
                    int result = num1 / num2; // This will cause ArithmeticException

                    // Example 2: NullPointerException
                    String str = null;
                    System.out.println(str.length()); // This will cause NullPointerException

                }
                catch (ArithmeticException e) {
                    System.out.println("Caught ArithmeticException: " + e.getMessage());
                }
                catch (NullPointerException e) {
                    System.out.println("Caught NullPointerException: " + e.getMessage());
                }
                catch (Exception e) {
                    System.out.println("Caught General Exception: " + e.getMessage());
                }

                System.out.println("Program continues after exception handling...");


    }
}
