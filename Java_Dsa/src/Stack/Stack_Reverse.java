package Stack;
import java.util.*;
public class Stack_Reverse {
    public static void main(String[] args){
   Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        Reverse(st);
       System.out.println(st);

    }
    static void Reverse(Stack<Integer> st ){
        if(st.isEmpty()){
            return;
        }
       int t =  st.pop();
        Reverse(st);
       add(st,t);
    }
    public static void add(Stack<Integer> st , int x){
        if(st.isEmpty()){
            st.push(x);
            return;
        }
        int t =  st.pop();
        add(st,x);
        st.push(t);
    }
}
