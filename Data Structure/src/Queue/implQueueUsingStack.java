package Queue;

import java.util.Stack;

// Approach : 1
// Push all elements to stack2
// add element to stack1
// Pop from stack2 to stack1

public class implQueueUsingStack {
    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    public void push(int num){
        if(s1.isEmpty()) {
            s1.push(num);
        }else {
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            s1.push(num);
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }
    }

    public void pop(){
        if(s1.isEmpty()){
            System.out.println("Queue is empty");
        }else {
            s1.pop();
        }
    }

    public void print(){
        if(s1.isEmpty()){
            System.out.println("Queue is empty");
        }else {
            System.out.println(s1);
        }
    }

    public void top(){
        if(s1.isEmpty())
        {
            System.out.println("Queue is empty");
        }else {
            System.out.println(s1.peek());
        }
    }


    public static void main(String[] args) {
        implQueueUsingStack queue = new implQueueUsingStack();
        queue.push(1);
        queue.push(2);
        queue.push(3);
        queue.push(4);
        queue.print();
        queue.pop();
        queue.print();
        queue.top();
        queue.pop();
        queue.pop();
        queue.pop();
        queue.pop();
        queue.print();
        queue.push(5);
        queue.push(6);
        queue.push(7);
        queue.print();
        queue.top();
        queue.pop();
        queue.print();
    }
}

// Approach : 2
// Push all elements to stack1
// Pop from stack1 to stack2
// Push element to stack1
// Pop from stack2
class implQueueUsingStackApp2{
    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    public void push(int num){
        s1.push(num);
        System.out.println("Pushed element is: "+num);
    }
    public void pop(){
        if(!s2.empty()){
            s2.pop();
        }
        else if(s1.isEmpty() && s2.isEmpty()){
            System.out.println("Queue is empty");
        }
        else {
            while(s1.size() > 0){
                s2.push(s1.peek());
                s1.pop();
            }
            s2.pop();
        }
        System.out.println("Popped element is: "+s2);
    }

    public void print(){
        System.out.println("Queue elements are s1: "+s1);
        System.out.println("Queue elements are s2: "+s2);
    }

    public void top(){
        if(!s2.isEmpty()) {
            System.out.println("Top element is: "+ s2.peek());
        }else {
            while(s1.size() > 0){
                s2.push(s1.peek());
                s1.pop();
            }
            System.out.println("Top element is: "+  s2.peek());
        }
    }

    public static void main(String[] args) {
        implQueueUsingStackApp2 queue = new implQueueUsingStackApp2();
        queue.push(1);
        queue.push(2);
        queue.push(3);
        queue.push(4);
        queue.print();
        queue.pop();
        queue.print();
        queue.top();
        queue.pop();
        queue.pop();
        queue.pop();
        queue.pop();
        queue.print();
        queue.push(5);
        queue.push(6);
        queue.push(7);
        queue.print();
        queue.top();
        queue.pop();
        queue.print();
    }
}
