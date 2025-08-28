package exception;

public class NestedException {
        public static void main(String[] args) {


            try {
                // Outer try block
                System.out.println("Outer try block starts.");

                int[] numbers = {10, 20, 30};

                try {
                    // Inner try block
                    System.out.println("Inner try block starts.");
                    int result = numbers[5] / 0;  // Two possible errors
                    System.out.println("Result: " + result);
                }
                catch (ArithmeticException e) {
                    System.out.println("Caught ArithmeticException in inner block: " + e);
                }

                // Code after inner try
                System.out.println("Now accessing invalid index...");
                System.out.println(numbers[10]);  // ArrayIndexOutOfBoundsException
            }
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Caught ArrayIndexOutOfBoundsException in outer block: " + e);
            }

            System.out.println("Program continues normally...");
        }
    }


