class A5
{
    static int a = 1;
    static int b = 2;
    int c = 3;
    int d = 4;
    void studentDetails()
    {
        int e = 5;
        int f = 6;
        System.out.println(a+"..."+b+"..."+c+"..."+d+"..."+e+"..."+f);
    }
    void studentInformation()
    {
        int g = 7;
        System.out.println(a+"..."+b+"..."+c+"..."+d+"..."+g);
    }
    public static void main(String[] args)
    {
        A5 p = new A5();
        System.out.println("..................");
        p.studentDetails();
        p.studentInformation();
    }
}
/**
..................
1...2...3...4...5...6
1...2...3...4...7
 */

 class Student 
 {
    static String sname = "somu";
    static String sroll= 101;
    int sid = 111;
    double smark = 8.9;

    void studentDetails()
    {
        String address = "BBSR";
        char gender = 'M';

        System.out.println("My Name is : "+Student.sname);
        System.out.println("My Roll is : "+Student.sroll);
        System.out.println("My Id is : "+sid);
        System.out.println("My Mark is : "+smark);
        System.out.println("My Address is : "+address);
        System.out.println("My Gender is : "+gender);
    }
    void studentInformation()
    {
        long smob = 7328080877 ;
        System.out.println("My Name is : "+Student.sname);
        System.out.println("My Roll is : "+Student.sroll);
        System.out.println("My Id is : "+sid);
        System.out.println("My Mark is : "+smark);
        System.out.println("My Mobile Number is : "+smob);
        

    }
    public static void main(String[] args)
    {
        ass
    }
 }