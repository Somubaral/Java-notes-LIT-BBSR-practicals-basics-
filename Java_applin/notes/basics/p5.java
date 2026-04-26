// write a java progaram enter two integer no. by using command line argument and display them.

class Test
{
    public static void main(String[] args) 
    {
        System.out.println(Integer.parseInt(args[0]));
        System.out.println(Integer.parseInt(args[1]));
        System.out.println(Integer.parseInt(args[0])+Integer.parseInt(args[1]));
    }
}
 
// o/p 
// PS D:\Java_applin\notes\basics> java Test 10 200
// 10
// 200
// 210
