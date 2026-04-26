import java.util.*;
class underAgeException extends Exception
{
	underAgeException()
	{
	super("You are UnderAge .");
	}
	underAgeException(String message)
	{
	super(message);
	}
}
class voting{
public static void main(String[] args)
	{
	Scanner sc=new Scanner(System.in);
System.out.println("Enter your Age : ");
int age =sc.nextInt();
try
{
if(age<18)
	{
	throw new underAgeException("You are not eligible to Vote . ");
	}
else
	{
	System.out.println("You can Vote . ");
	}
}
catch(underAgeException e)
	{
		e.printStackTrace();
	}	
	}
}
