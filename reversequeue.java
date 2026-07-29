import java.util.*;
public class reversequeue{
    public static void main(String[] args){
        Queue<Integer> q=new Linkedlist<>();
        q.offer(10);
        q.offer(11);
        q.offer(102);
        q.offer(13);
        System.out.println("present queue");
        Stack<Integer> st=new Stack<>();
        while(!q.isEmpty()){
            st.push(q.poll());

        }
        while(!st.isEmpty()){
            q.offer(st.pop());

        }
        System.out.println("Reversed queue");


    }
    
}