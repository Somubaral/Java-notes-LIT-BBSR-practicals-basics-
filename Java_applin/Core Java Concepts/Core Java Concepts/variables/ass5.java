class ass5{

static String name ="Asutosh";
static int sroll=101;
int sid=101;
double smark=8.9;

void studentDetails(){
String address="BBSR";
char gender='M';
System.out.println("--------calling Method-----");
System.out.println("My name is :"+ ass5.name);
System.out.println("My roll No. is :"+ass5.sroll);
System.out.println("My id is : "+sid);
System.out.println("My Mark is :"+smark);
System.out.println("My address is :"+ address );
System.out.println("My gender is :"+ gender);


}
static void studentInformation(){
System.out.println("--------calling Method-----");
long smob=6370707232l;
char gender='M';
ass5 stu=new ass5();
System.out.println("My name is :"+ ass5.name);
System.out.println("My roll No. is :"+ass5.sroll);
System.out.println("My id is : "+stu.sid);
System.out.println("My Mark is :"+stu.smark);
System.out.println("My mobile No is :"+smob);
}
public static void main(String[] args){
ass5 student=new ass5();
student.studentDetails();
System.out.println("-----------------");
student.studentInformation();
}
}