import java.util.*;
class Calculator{
    void calculate(int a,int b) throws Exception 
	{
        System.out.println("Calculate() Method");
        System.out.println("-------------------");
        System.out.println("Addition = "+(a+b));
        throw new Exception();
    }
    public static void main(String[] args){
        Calculator c =new Calculator();
       try
	{
	 c.calculate(10,20);
	}
       catch (Exception e) {
        System.out.println("An exception occurred: " + e);
    }
        
    }
}