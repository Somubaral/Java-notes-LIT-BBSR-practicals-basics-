class A1{}
class A2{}
class A3{}
class A4{}
class Ass2{

	static A1 t1(){
System.out.println("t1() method(static)....");
System.out.println("----------------");
A1 t=new A1();
return t;
}

	A2 t2(){
System.out.println("t2() method(non-static)....");
System.out.println("----------------");
return new A2();
}
	
	static A3 t3(){
System.out.println("t3() method(static)....");
System.out.println("----------------");
A3 t=new A3();
return t;
}

	A4 t4(){
System.out.println("t4() method(non-static)....");
System.out.println("----------------");
return new A4();
}
public static void main(String[] args)
{
System.out.println("calling Static methodS()....");
System.out.println("====================");
System.out.println();
System.out.println("static method t1()(call by class name)  returns a value :"+Ass2.t1());
System.out.println("static method t1()(direct call)  returns a value :"+t1());

Ass2 t=new Ass2();


A1 a=new A1();
a=t.t1();
System.out.println("static method t1()  returns a value :"+a);


System.out.println();System.out.println();

System.out.println("====================");
System.out.println();
System.out.println("static method t3()(call by class name)  returns a value :"+Ass2.t3());
System.out.println("static method t3()(direct call)  returns a value :"+t3());
A3 b=new A3();
b=t.t3();
System.out.println("static method t3() returns a value :"+b);




System.out.println("calling non-Static method()....");
System.out.println("====================");
System.out.println();
//System.out.println("non-static method t2()  returns a value :"+Ass2.t2());
//System.out.println("non-static method t2()  returns a value :"+t2());
A2 t1=new A2();
t1=t.t2();
System.out.println("non-static method t2()  returns a value :"+t1);
A4 p=new A4();
p=t.t4();
System.out.println("non-static method t2()  returns a value :"+p);
}
}