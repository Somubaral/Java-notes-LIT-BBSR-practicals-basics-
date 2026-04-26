class Test{
    String name="Kanha";
    static Test t1;//static reference
    Test t2;//non-static reference
    public static void main(String[] args) {
        Test t3;//local variable
        System.out.println(t1);
        System.out.println(Test.t1);
        System.out.println(new Test().t1);

        // System.out.println(t2);
        // System.out.println(t1.t2);
        System.out.println(new Test().t2);

        // System.out.println(t3);
        t3=t1;
        System.out.println("t3 :"+t3);



        System.out.println("------------------------");


        t1=new Test();
        System.out.println(t1);
        
        System.out.println(t1.t2);
        t1.t2=new Test();
        System.out.println(t1.t2);


        t3=new Test();
        System.out.println(t3);


        System.out.println();
        System.out.println(t1.name+"..."+t1.t2.name+"..."+t3.name);
    }
}