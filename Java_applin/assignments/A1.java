class A1 
{
    static int a = 100;
    static int b = 200;
    public static void main(String[] args)
    {
        System.out.println(a+"..."+b);//Directly
        System.out.println(A1.a+"..."+A1.b);// By Class Name
        A1 T = new A1();
        System.out.println(T.a+"..."+T.b);// by obj name
    }
}
/* o/p 
100...200
100...200
100...200
*/