package Queue;
//Liner Queue not used much becuase peeche vaale uess kar sakte sabko
//peeche le jana padega jisse complextiy badh jayega isliye goes with circular queue
public class Queue {
    private int[] arr;
    private  int front = 0;
    private int size = 0;
    public Queue(){
        this(5);
    }
    public Queue(int n){
        arr = new int[n];
    }
    public boolean isEmpty(){
        return size == 0;
    }
    public int size(){
        return size;
    }
    public boolean isFull(){
        return size == arr.length;
    }
    public void Enqueue(int item) throws Exception{
        if(isFull()){
            throw new Exception("queue is full");
        }
      int idx = (front+size)%arr.length;
   arr[idx] = item;
   size++;
    }
    public int  Dequeue()throws Exception {
        if(isFull()) {
            throw new Exception("queue empty");
        }
        int item = arr[front];
        front = (front+1)%arr.length;
        size--;
        return item;
    }
    public int getFront()throws Exception{
        if(isFull()){
            throw new Exception("Queue is empty");
        }
        int item = arr[front];
        return item;
    }
    public void Display(){
        for(int i =  0 ; i< size; i++){
            int idx = (front+i)%arr.length;
            System.out.print(arr[idx]+" ");
        }
    }
}
