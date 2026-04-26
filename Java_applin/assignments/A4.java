class A4
{
    static int a = 2;
    static int b = 4;
    int c = 6;
    int d = 8;

    void m1()
    {
        System.out.println(a+"..."+b);//directly
         //System.out.println(C+"..."+d);//non-static variable b cannot be referenced from a static context
         System.out.println(A4.a+"..."+A4.b);//by class name
          //System.out.println(A4.c+"..."+A4.d);//non-static variable d cannot be referenced from a static context
          A4 p = new A4();
          System.out.println(p.a+"..."+p.b);// by obj name
          System.out.println(p.c+"..."+p.d);// by obj name 
    }
    public static void main(String[] args)
    {
        System.out.println(a+"..."+b);//directly
         //System.out.println(C+"..."+d);//non-static variable b cannot be referenced from a static context
         System.out.println(A4.a+"..."+A4.b);//by class name
          //System.out.println(A4.c+"..."+A4.d);//non-static variable d cannot be referenced from a static context
          A4 q = new A4();
          System.out.println(q.a+"..."+q.b+"..."+q.c+"..."+q.d);// by obj name
          System.out.println("..................");
          q.m1();
    }
}
/**
2...4
2...4
2...4...6...8
..................
2...4
2...4
2...4
6...8
 */