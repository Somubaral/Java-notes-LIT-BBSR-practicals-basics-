/* Write a java program enter ur name , roll, mark by using command line argument and display your details*/
 


class MyDetails
{
 public static void main(String[] args)
{
     String name = args[0];
      int roll = Integer.parseInt(args[1]);
      double mark = Double.parseDouble(args[2]);


  System.out.println("MY name is  "+name);
 System.out.println("MY Roll is  "+roll);
 System.out.println("MY mark is "+mark);
}
}