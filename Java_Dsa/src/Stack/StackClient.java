package Stack;

public class StackClient {
    public static void main(String[] args) throws Exception{
    Stack_1_Day st = new Stack_1_Day();
    st.push(10);
    st.push(50);
    st.push(40);
    st.push(20);
    st.push(10);
    st.push(5);

//    System.out.println(st.pop());
    st.Display();
    }
}
