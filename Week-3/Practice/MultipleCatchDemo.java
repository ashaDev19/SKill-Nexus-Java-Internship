
package practice;

public class MultipleCatchDemo {

    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;

            int result = a / b;

            int arr[] = {1, 2, 3};

            System.out.println(arr[5]);
            System.out.println(result);
        }

        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of range!");
        }

        catch (Exception e) {
            System.out.println("An unexpected error occurred!");
        }
    }
}
