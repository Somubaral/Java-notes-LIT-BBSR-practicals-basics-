import java.util.*;

class Test {
    public static void main(String[] args) {
        TreeMap<Character, String> map3 = new TreeMap<Character, String>();
        map3.put('j', "Java");
        map3.put('a', "Adv_java");
        map3.put('p', "php");
        map3.put('h', "Hybernate");
        map3.put('P', "Python");
        map3.put('s', "Spring");
        map3.put('o', "Oracle");
        System.out.println(map3);
        System.out.println(map3.firstEntry());
        System.out.println((map3.lastEntry()));
        System.out.println(map3.keySet());
        System.out.println(map3.containsKey('j'));
        System.out.println(map3.containsKey('l'));
        System.out.println(map3.get('j'));
        System.out.println("Removed the key and value at 'j'"+map3.remove('j'));
        System.out.println(map3);

    }

}