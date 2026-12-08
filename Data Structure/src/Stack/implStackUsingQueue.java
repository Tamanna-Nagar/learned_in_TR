package Stack;

import java.util.ArrayDeque;

public class implStackUsingQueue {
    ArrayDeque<Integer> queue = new ArrayDeque<Integer>();

    public void push(int num){
        queue.offerLast(num);
        System.out.println("Pushed element: " + num);
    }

    public void pop(){
        if(queue.isEmpty())
        {
            System.out.println("Stack is empty");
        }
        else
        {
            System.out.println("Popped element: " + queue.peekLast());
            queue.pollLast();
        }
    }

    public int size(){
        System.out.println("Size of stack is: " + queue.size());
        return queue.size();
    }

    public int top(){
        if(queue.isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        else
        {
            System.out.println("Top element is: " + queue.peekLast());
            return queue.peekLast();
        }
    }

    public void print(){
        System.out.println("Stack elements are: ");
        for(int i=0; i<queue.size(); i++){
            System.out.print(queue.toArray()[i] + ",");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        implStackUsingQueue stack = new implStackUsingQueue();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.print();
        stack.pop();
        stack.size();
        stack.print();
        stack.top();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.push(40);
        stack.push(50);
        stack.push(60);
        stack.print();
        stack.top();
        stack.size();
    }
}
