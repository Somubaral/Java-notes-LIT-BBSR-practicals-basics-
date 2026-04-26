class Test implements Runnable{
public void run(){
String name =Thread.currentThread().getName();
if(name.equals("Thread0")){
System.out.println("Hi : "+name);
}
else{
System.out.println("Hlo : "+name);
}
}
public static void main(String[] args){
System.out.println("Hello : "+Thread.currentThread().getName());

Test t1=new Test();
Thread th1=new Thread(t1);
th1.start();
Test t2=new Test();
Thread th2=new Thread(t2);
th2.start();
Test t3=new Test();
Thread th3=new Thread(t3);
th3.start();

}
}