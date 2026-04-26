class Test{
    Test(){
        this(100);
        System.out.println("Test() with 0-arguments.");
    }
    Test(int x){
        this("Kanha",13);
        System.out.println("Test() with 1-arguments.");
    }
    Test(String a,int x){
        
        System.out.println("Test() with 2-arguments.");
    }
    public static void main(String[] args) {
        new Test();
    }
}