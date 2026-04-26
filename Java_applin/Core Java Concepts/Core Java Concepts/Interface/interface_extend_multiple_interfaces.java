interface Test{
void m1();
}
interface Demo extends Test{
void m2();
}
interface Fun extends Demo{
void m3();
}
class Main implements Fun{
public void m1(){
System.out.println("m1() method of Test Interface .");
}
public void m2(){
System.out.println("m2() method of Demo Interface .");
}
public void m3(){
System.out.println("m3() method of Fun Interface .");
}
public static void main(String[] args){
Test obj1=new Main();
obj1.m1();
Demo obj2=new Main();
obj2.m2();
Fun obj3=new Main();
obj3.m3();
}
}