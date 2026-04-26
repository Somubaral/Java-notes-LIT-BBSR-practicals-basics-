import java.util.*;
class Test{
public static void main(String[] args){
System.out.println("=======HashTable Tutorial=======");
Hashtable<Integer,String> map2=new Hashtable<Integer,String>();
System.out.println(map2);
map2.put(1,"Raja");
map2.put(5,"Kanha");
map2.put(3,"Asima");
map2.put(2,"Soni");
map2.put(7,"Amrit");
System.out.println(map2);
map2.put(3,"Gitanjali");
System.out.println(map2);

}
}