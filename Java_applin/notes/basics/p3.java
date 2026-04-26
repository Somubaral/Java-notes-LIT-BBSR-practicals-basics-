class employee
{
 static String ename = "somu";
 int eid = 111;
}

class test
{
public static void main(String[] args)
{
    /*directly */
    // System.out.println(ename); // error
    // System.out.println(eid);  // error


    // by class name
    System.out.println(employee.ename);
    // System.out.println(employee.eid); // p3.java:18: error: non-static variable eid cannot be referenced from a static context

    // by Object name

    employee e = new employee();
    System.out.println(e.ename);
    System.out.println(e.eid);
    

}

}