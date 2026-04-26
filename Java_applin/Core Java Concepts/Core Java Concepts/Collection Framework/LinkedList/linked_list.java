import java.util.*;

class Test {
    public static void main(String[] args) {
        LinkedList ls = new LinkedList();
        System.out.println(ls);
        System.out.println(ls.isEmpty());
        ls.add(123);
        ls.add(111);
        ls.add(234);
        ls.add("kanha");
        ls.add(234.4);
        ls.add(true);
        System.out.println(ls);
        ls.addFirst(666);
        ls.addLast(34);
        System.out.println(ls);
        System.out.println(ls.isEmpty());


    }
}