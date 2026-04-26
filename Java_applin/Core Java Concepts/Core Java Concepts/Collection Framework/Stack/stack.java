import java.util.*;
class Test{
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<Integer>();
        st.push(111);
        st.push(222);
        st.push(333);
        st.push(555);
        st.push(444);
        st.push(222);
        
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.search(222));
        st.pop();
        System.out.println(st);
        System.out.println(st.size());
        st.clear();
        System.out.println(st);




    }
}