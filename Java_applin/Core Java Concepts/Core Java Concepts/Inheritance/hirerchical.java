class A{
int a=10;
A(){
System.out.println("-----A-class-----");
}
}
class B extends A{
int b=20;
B(){
System.out.println("-----B-class-----");
}}
class C extends B{
int c=30;
C(){
System.out.println("-----C-class-----");
}}
class D extends C{
int d=40;
D(){
System.out.println("-----D-class-----");
}}
class Test{
public static void main(String[] args){
A obj1=new A();
System.out.println("Value of A is :"+obj1.a);
System.out.println("========================");

B obj2=new B();
System.out.println("Value of A is :"+obj2.a);
System.out.println("Value of B is :"+obj2.b);
System.out.println("========================");


C obj3=new C();
System.out.println("Value of A is :"+obj3.a);
System.out.println("Value of B is :"+obj3.b);
System.out.println("Value of C is :"+obj3.c);
System.out.println("========================");


D obj4=new D();
System.out.println("Value of A is :"+obj4.a);
System.out.println("Value of B is :"+obj4.b);
System.out.println("Value of C is :"+obj4.c);
System.out.println("Value of C is :"+obj4.d);
System.out.println("========================");
}}