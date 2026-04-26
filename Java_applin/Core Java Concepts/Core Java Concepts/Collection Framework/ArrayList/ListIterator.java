
import java.util.*;
class Test{
public static void main(String[] args) {
    ArrayList<Character> list=new ArrayList<Character>();
    System.out.println(list);
    list.add('k');
    list.add('a');
    list.add('n');
    list.add('h');
    list.add('a');
System.out.println(list);

ListIterator<Character> itr=list.listIterator();



System.out.println("Forward Traversal by listIterator() method");
//traversing forward by listIterator() method
while (itr.hasNext()) {
    System.out.println(itr.next());
}

System.out.println();



System.out.println("Backward Traversal by listIterator() method");
//traversing Backward by listIterator() method
while (itr.hasPrevious()) {
    System.out.println(itr.previous());
}

}
}