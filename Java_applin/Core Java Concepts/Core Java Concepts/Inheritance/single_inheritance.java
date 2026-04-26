class A
{
int a=10;
}
class B extends A
{
int b=15;
}
class Test{
public static void main(String[] args){
A obj1=new A();
System.out.println(obj1.a);
//System.out.println(obj1.b);
B obj2=new B();
System.out.println(obj2.a);
System.out.println(obj2.b);
}}