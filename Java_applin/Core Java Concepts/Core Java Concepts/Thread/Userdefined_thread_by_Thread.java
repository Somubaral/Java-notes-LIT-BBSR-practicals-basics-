class Test extends Thread {
    public void run() {
        System.out.println("Hi : " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        System.out.println("Hello ! Good AfterNoon . " + Thread.currentThread().getName());
        Test t1 = new Test();
        t1.start();
        Test t2 = new Test();
        t2.start();
        Test t3 = new Test();
        t3.start();

    }
}