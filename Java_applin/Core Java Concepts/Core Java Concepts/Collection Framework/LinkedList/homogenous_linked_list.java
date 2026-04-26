import java.util.*;
class Test{
public static void main(String[] args) {
    LinkedList<Integer> list=new LinkedList<Integer>();//using Generics <Wrapper Class>
    System.out.println(list);
    list.add(52);
    list.add(22);
    list.add(12);
    list.add(43);
    list.addFirst(108);
     list.addLast(12);
    list.add(1,34);
    System.out.println(list);
    System.out.println("Index of 12 is : "+list.indexOf(12));
    System.out.println("Last index of 12 is : "+list.lastIndexOf(12));
    Collections.sort(list);//sort and update the Linked-List
    System.out.println(list);
    System.out.println(list.size());
    System.out.println(list.get(3));
    System.out.println("First Element :"+list.getFirst());
    System.out.println("Last Element :"+list.getLast());
    }
}
