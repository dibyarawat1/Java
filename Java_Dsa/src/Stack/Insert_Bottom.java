package Stack;
import java.util.*;
public class Insert_Bottom {
    public static void main(String[] args){
        Stack<Integer> st = new Stack<>();
        st.push(20);
        st.push(30);
        st.push(40);

        insertLast(st,-7);
        System.out.println(st);
        reverse(st);
        System.out.print(st);
    }
    static void insertLast(Stack<Integer> st,int item){
        if(st.isEmpty()){
            st.push(item);
            return;
        }//tc O(N) AND SPACE O(N)
        int x = st.pop();
        insertLast(st,item);
        st.push(x);


    }
    static void reverse(Stack<Integer> st){
        if(st.isEmpty()){
            return;
        }
        int x = st.pop();
        reverse(st);
        insertLast(st,x);
    }
}
