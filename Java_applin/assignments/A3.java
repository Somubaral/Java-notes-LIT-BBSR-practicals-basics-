class A3
{
    static int a = 20;
    int b = 40;

    static void m1()
    {
         System.out.println(a);//directly
         //System.out.println(b);//non-static variable b cannot be referenced from a static context
         System.out.println(A3.a);// by class name
         //System.out.println(A3.b);//error: non-static variable b cannot be referenced from a static context
         A3 p = new A3();
         System.out.println(p.a+"..."+p.b);// by obj name
        



    }
    void m2()
    {
        System.out.println(a+"..."+b);// direcrtly
        //System.out.println(A2.a+"..."+A2.b);// by class name //error: non-static variable a cannot be referenced from a static context
        A3 q = new A3();
        System.out.println(q.a+"..."+q.b);// by obj name
    }
    public static void main(String[] args)
    {
        A3 s = new A3();
        System.out.println(s.a+"..."+s.b);
        System.out.println("..............");
        s.m1();
         s.m2();

        
    }

}

/**
20...40
..............
20
20
20...40
20...40
20...40
 */