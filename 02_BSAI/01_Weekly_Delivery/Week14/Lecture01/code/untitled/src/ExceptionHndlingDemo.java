import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHndlingDemo {
    // try
    // catch
    // finally
    // throw
    // thorws


    public static void main(String[] args) {
        System.out.println("Welcome to my application");
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter numer: ");
      int a;
      int b;

        //risky
        try {
            a=input.nextInt();
            b=input.nextInt();
            System.out.println(a / b);
            System.out.println("code executed successfully");
        }

        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }
        catch (InputMismatchException | NullPointerExceptiona e) {
            System.out.println("Input Mismatch");
        }
        catch (Exception e){}
        catch (Throwable e){}

        System.out.println("Thank you for using this application");
    }
}
