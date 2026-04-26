import java.util.*;
class Test{
    public static void main(String[] args) {
        Deque<Integer> dq=new LinkedList<Integer>();
        System.out.println(dq);
        dq.add(111);
        dq.add(222);
        dq.add(333);
        dq.add(444);
        dq.add(555);
        System.out.println(dq);
        dq.removeFirst();
        dq.removeLast();
        System.out.println(dq);
        // dq.remove();
        // dq.removeAll(dq);//This line will delete all the Deque in the Memory . 
        System.out.println(dq);
    }
}