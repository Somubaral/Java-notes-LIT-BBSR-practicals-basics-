class Silence{}
class Chandra{}
class Smile{}
class Sandip{}
class Dusta{}
class X{}
class Y{}
class Z{}

class Test{
void m1(Silence s, Chandra moon){

System.out.println("m1() method ....");
System.out.println("=================");
System.out.println("The value of S : "+ s);
System.out.println("The value of Chandra is :"+ moon);
}
static void m2(Smile smile ,Sandip bhanaja, Dusta d){
System.out.println("m2() method ...");
System.out.println("=================");
System.out.println("The value of smile is :"+ smile);
System.out.println("The value of bhanaja is :"+bhanaja);
System.out.println("THE VALUE OF D IS :"+d);
}
void m3(X x,Y y ,Z z){
System.out.println("m3() method....");
System.out.println("=================");
System.out.println("The value of X is :"+ x);
System.out.println("The value of Y is :"+ y);
System.out.println("The value of Z is :"+ z);

}
public static void main (String[] args){
Test obj=new Test();
Silence silent= new Silence();
Chandra moon=new Chandra();
obj.m1(silent,moon);
System.out.println( );
Smile luha=new Smile();
Sandip bhanja=new Sandip();
Dusta mahadusta=new Dusta();

Test.m2(luha,bhanja,mahadusta);
System.out.println( );

X x=new X();
Y y=new Y();
Z z=new Z();
obj.m3(x,y,z);
}
}