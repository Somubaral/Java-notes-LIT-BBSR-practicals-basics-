class Chandra{
	Chandra getJava(){
		System.out.println("getJava() method ...");
		System.out.println("-----------------------");
		Chandra MOON=new Chandra();
		return MOON;
	}
	Chandra setJava(){
		System.out.println("setJava() method ...");
		System.out.println("-----------------------");
		return new Chandra();
	}
	Chandra javaDetails(){
		System.out.println("javaDetails() method ...");
		System.out.println("-----------------------");
		return this;
	}

	public static void main(String[] args) {
		Chandra c=new Chandra();
		c=c.getJava();
		System.out.println("getJava() method returns value :"+c);
		System.out.println();
		Chandra c2=new Chandra();
		c2=c2.setJava();
		System.out.println("setJava() method returns value :"+c2);
		System.out.println();
		Chandra c3=new Chandra();
		c3=c3.javaDetails();
		System.out.println("javaDetails() method returns value :"+c3);

	}
}