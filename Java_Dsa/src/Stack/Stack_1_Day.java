package Stack;
import java.util.*;
public class Stack_1_Day {
    private int[] arr;
    private int idx = -1;

    public Stack_1_Day() {
        this(5);
    }

    public Stack_1_Day(int n) {
        arr = new int[n];
    }

    public boolean isEmpty() {
        return idx == -1;
    }

    public void push(int item) throws Exception {
        if(isFull()){
            throw new Exception("stack is full");
        }
        arr[++idx] = item;
    }

    public int size() {
        return idx + 1;
    }

    public boolean isFull() {
        return size() == arr.length;
    }

    public int pop() {
        int x = arr[idx--];
        return x;
    }

    public int peek() {
        int x = arr[idx];
        return x;
    }

    public void Display() {
        for (int i = 0; i <= idx; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
   // public static void main(String[] args){
//        Stack<Integer> st = new Stack<>();

//        System.out.println(st.capacity());
//        st.push(10);
//        st.push(20);
//        st.push(30);
//
//        add(st,-7);
//        System.out.println(st);
//        System.out.println( st.pop());
//        System.out.println(st.peek());
//        for(int x : st){
//            System.out.print(x+" ");
//        }st.push(30);
//        System.out.println(st);

//   Ques.  stack ke bottom mai -7 ko add karana hai
//    public static void add(Stack<Integer> st , int x){
//        if(st.isEmpty()){
//            st.push(x);
//            return;
//        }
//       int t =  st.pop();
//        add(st,x);
//        st.push(t);
//    }

