import java.util.*;
class Test{
    public static void main(String[] args) {
        HashSet<Integer> set1=new HashSet<Integer>();
        System.out.println(set1);
        TreeSet<Integer> set2=new TreeSet<>();
        System.out.println(set1);
        System.out.println(set2);
        int [] arr={80,10,20,30,40,50};
        for (int x: arr) {
            set1.add(x);
            set2.add(x);
        }
        // set2.remove(20);
        System.out.println(set2);
        System.out.println(set1);
        System.out.println(set1.size());
        System.out.println(set2.size());
    }
}