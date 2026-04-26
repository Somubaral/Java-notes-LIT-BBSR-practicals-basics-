import java.util.*;

class Demo{
    public static void main(String[] args) {
        try {
            int num1 = Integer.parseInt(args[0]);
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the second number :");
            int num2 = sc.nextInt();
            System.out.println("Division = " + (num1 / num2));
        }
        catch(Exception e){
            System.out.println("Handled by Parameter Exception !");
        }
    }
}