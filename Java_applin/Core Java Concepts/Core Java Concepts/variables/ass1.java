class Test
{

static int num=10;
static int num2=25;

public static void main (String[] args){
System.out.println(num);
System.out.println(Test.num);
Test t1=new Test();
System.out.println(t1.num);

System.out.println("------------");

System.out.println(num2);
System.out.println(Test.num2);
Test t2=new Test();
System.out.println(t2.num2);

}
}