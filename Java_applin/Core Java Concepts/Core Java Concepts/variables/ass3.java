class ass3{
static int a=10;
int b=20;
static void m1()
{
System.out.println("-------Call in STATIC Method ------"); 
System.out.println("-------Calling 'A'---------");
System.out.println(a);
System.out.println(ass3.a);
ass3 t1=new ass3();
System.out.println(t1.a);
System.out.println("-------Calling 'B'---------");
//System.out.println(b);
//System.out.println(ass3.b);
System.out.println(t1.b);
}
void m2()
{
System.out.println("-------Call in NON-STATIC Method ------"); 
System.out.println("-------Calling 'A'---------");
System.out.println(a);
System.out.println(ass3.a);
ass3 t1=new ass3();
System.out.println(t1.a);
System.out.println("-------Calling 'B'---------");
System.out.println(b);
//System.out.println(ass3.b);
System.out.println(t1.b);
}
public static void main (String[] args)
{
System.out.println("-------Call in MAIN Method -------------");
System.out.println("-------Calling 'A'---------");
System.out.println(a);
System.out.println(ass3.a);
ass3 t1=new ass3();
System.out.println(t1.a);
System.out.println("-------Calling 'B'---------");
//System.out.println(b);
//System.out.println(ass3.b);
System.out.println(t1.b);



t1.m1();
t1.m2();
}
}