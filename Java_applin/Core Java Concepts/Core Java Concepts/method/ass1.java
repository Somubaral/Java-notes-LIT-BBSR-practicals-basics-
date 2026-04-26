class Ass1{
static Ass1 t1(){
System.out.println("t1() method(static)....");
System.out.println("----------------");
Ass1 t=new Ass1();
return t;
}
Ass1 t2(){
System.out.println("t2() method(non-static)....");
System.out.println("----------------");
return this;
}

public static void main(String[] args)
{
System.out.println("calling Static method()....");
System.out.println("====================");
System.out.println();
System.out.println("static method t1()  returns a value :"+Ass1.t1());
System.out.println("static method t1()  returns a value :"+t1());
Ass1 t=new Ass1();
t=t.t1();
System.out.println("static method t1()  returns a value :"+t);


System.out.println();System.out.println();


System.out.println("calling non-Static method()....");
System.out.println("====================");
System.out.println();
//System.out.println("non-static method t2()  returns a value :"+Ass1.t2());
//System.out.println("non-static method t2()  returns a value :"+t2());
Ass1 t1=new Ass1();
t1=t.t2();
System.out.println("non-static method t2()  returns a value :"+t1);
}
}