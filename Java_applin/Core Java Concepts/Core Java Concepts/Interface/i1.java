interface Test {
    int a = 10; // implicitly public, static, and final
    public static final int b = 20; // explicitly public, static, and final

    void m1(); // abstract method

    static void m2() { // static method
        System.out.println("m2() method...");
    }
}

public class Main {
    public static void main(String[] args) {
        // Test t = new Test(); // Cannot instantiate the interface Test

        System.out.println(Test.a + "   " + Test.a); // Accessing the static variable a from interface Test
        Test.m2(); // Calling the static method m2 from interface Test
    }
}
