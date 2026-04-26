class Demo{}
class Student{}
class Employee{}
class Test{

	Demo m1(){
		System.out.println("m1() method...");
		System.out.println("--------------------");
		Demo d=new Demo();
		return d;
	}

	static Student m2(){
		System.out.println("m2() method...");
		System.out.println("------------------------");
		return new Student();
	}

	Employee m3(){
		System.out.println("m3() method......");
		System.out.println("-----------------");
		return new Employee();
	}

	public static void main(String[] args) {
		Test t = new Test();

		Demo d1=new Demo();
		d1=t.m1();
		System.out.println("m1() method returns value : "+d1);
		
		Student d2=new Student();
		d2=Test.m2();
		System.out.println("m2() method returns value : "+d2);
		
		Employee d3=new Employee();
		d3=t.m3();
		System.out.println("m3() method returns value : "+d3);


	}
}