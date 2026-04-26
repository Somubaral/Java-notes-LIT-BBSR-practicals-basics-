class Parent {
    void m2() {
        System.out.println("m2() method of parent class . ");
    }
    void m1(){
        System.out.println("m1() method of Parent Class  . ");
    }
    Parent() {
        System.out.println("Parent Coonstructor");

    }
}

class Child extends Parent {
    void m2() {
        System.out.println("m2() method of child class ");
    }

    // void m1() {
    //     System.out.println("m1() method of child class ");
    // }

    Child(){
        System.out.println("Child Constructor ... ");
    }
}
class Main{
public static void main(String[] args) {
    System.out.println("Here is the main() method . ");
    Child c=new Child();
    c.m1();
}
}