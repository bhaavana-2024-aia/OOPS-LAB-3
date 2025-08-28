public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        int result = 0;

        try {
            // Arithmetic Exception (division by zero)
            result = numbers[0] / 0;
            
            // Array Index Out of Bounds Exception
            System.out.println("Accessing element at index 5: " + numbers[5]);

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception Caught: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds Exception Caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed: Cleaning up resources.");
        }

        System.out.println("Program continues after exception handling.");
    }
}
