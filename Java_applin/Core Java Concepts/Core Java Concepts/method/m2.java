//Example of methods returns variable also(variable may be static and may be non-static or may be local type)
class Test{
int m1(int x)
{
System.out.println("x = "+x);
return x;
}
int m2(int y)
{
System.out.println("y = "+y);
return y;
}
int addition(int a,int b)
{
return a+b;
}
public static void main(String[] args)
{
	Test t=new Test();
	System.out.println("Addition :"+t.addition(t.m1(5),t.m2(7)));
}
}