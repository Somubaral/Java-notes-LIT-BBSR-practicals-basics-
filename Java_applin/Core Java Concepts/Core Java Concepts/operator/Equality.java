class Demo{}
class Test extends Demo{
public static void main(String[] args){

System.out.println(10==30);
System.out.println('a'==98);
System.out.println(66.0=='B');
System.out.println('k'=='k');
System.out.println(true == false);
System.out.println("==================");
Test t1= new Test();
Test t2=new Test();
System.out.println(t1==t2);
System.out.println("==================");

Demo d1=new Demo();
Demo d2=new Demo();
System.out.println(d1==d2);
System.out.println("==================");

Thread th1=new Thread();
Thread th2=new Thread();
System.out.println(th1==th2);


java.util.Scanner sc=new java.util.Scanner(System.in);
java.util.Scanner cooler=new java.util.Scanner(System.in);

System.out.println(sc==cooler);
System.out.println(t1==d1);
//System.out.println(th1==sc);

Object obj1=new Object();
Object obj2=new Object();
System.out.println(obj1 == obj2);
System.out.println(t1==obj1);
System.out.println(d1==obj2);
System.out.println(th1==obj1);
System.out.println(cooler==obj2);

}
}