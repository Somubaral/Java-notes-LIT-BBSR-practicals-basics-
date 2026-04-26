class Test 
{
public static int a = 10;
protected static int b = 20;
static int c = 30;
private static int d = 40;
}

class Access
{
    public static void main(String[] args) 
   {
     System.out.println(Test.a);
     System.out.println(Test.b);
     System.out.println(Test.c);
    //  System.out.println(Test.d); //d has private access in Test
   }
}