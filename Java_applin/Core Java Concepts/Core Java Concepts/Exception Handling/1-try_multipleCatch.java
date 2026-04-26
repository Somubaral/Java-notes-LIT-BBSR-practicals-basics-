import java.util.*;

class Test {
    public static void main(String[] args) {
        try {
            int num1 = Integer.parseInt(args[0]);
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the second number :");

            int num2 = sc.nextInt();
            System.out.println("Division = " + (num1 / num2));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Enter any value at Command Line  !!");
        } catch (NumberFormatException e) {
            System.out.println("Enter an Integer Value at Command Line !! ");
        } catch (InputMismatchException e) {
            System.out.println("Enter an Integer value at the second Variable !!");
        }
        catch(ArithmeticException e){
            System.out.println("Dont divide by zero !");
        }
    }
}
