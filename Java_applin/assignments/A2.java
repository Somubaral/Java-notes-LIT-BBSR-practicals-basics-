class A2
{
    int a = 1000;
    int b = 2000;

    void m1()
    {
        System.out.println(a+"..."+b);// direcrtly 
        //System.out.println(A2.a+"..."+A2.b);// by class name //error: non-static variable a cannot be referenced from a static context
        A2 p = new A2();
        System.out.println(p.a+"..."+p.b);
    }
    public static void main(String[] args)
    {
        A2 q = new A2();
        System.out.println(q.a+"..."+q.b);// by obj name
        System.out.println("......................."); 
        q.m1();
    }

}
/* o/p
1000...2000
.......................
1000...2000
1000...2000
 */