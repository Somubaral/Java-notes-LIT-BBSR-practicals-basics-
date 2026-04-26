class Test{
    Test(){
        System.out.println("Test() constructor with 0 arguments");
    }
    Test(int x){
        System.out.println("Test() constructor with 1 arguments");
    }
    Test(char c,int d){
        System.out.println("Test() constructor with 2 arguments");
    }

    public static void main(String[] args) {
        new Test();
        new Test(10);
        new Test('a',12);
    }
}
