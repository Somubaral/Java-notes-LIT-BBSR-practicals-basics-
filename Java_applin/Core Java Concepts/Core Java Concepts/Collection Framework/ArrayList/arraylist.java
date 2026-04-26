import java.util.*;

class Test {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        // ArrayList list=new ArrayList();
        list.add(111);
        list.add(0, 222);
        list.add(1, 333);
        list.add(111);
        list.add(444);
        System.out.println(list);
        System.out.println(list.iterator());

        // Taversing by get() method
        for (int i = 0; i < list.size(); System.out.println(list.get(i++) + " ")) {
        }

        System.out.println("----------------Iteretor Interface and iterator() method--------------------");
        // Traversing by using Iterator interface
        Iterator<Integer> itr = list.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
        System.out.println("------------------------------------");
        list.remove(0);
        System.out.println(list);
        list.clear();
        System.out.println(list);

    }
}