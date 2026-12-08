package Stack;

import java.util.LinkedList;

public class stackImplWithLL {
    LinkedList<Integer> stack = new LinkedList<Integer>();
    int top =-1;

    public void push(int num){
        stack.add(num);
        top = top + 1;
        System.out.println("Pushed element is: " + num);
    }

    public void pop(){
        if(top == -1){
            System.out.println("Stack is empty");
        }else {
            System.out.println("Popped element is: " + stack.get(top));
            stack.remove(top);
            top = top - 1;
        }
    }

    public int size(){
        System.out.println("Size of stack is: " + (top+1));
        return top+1;
    }

    public int top(){
        if(top == -1){
            System.out.println("Stack is empty");
            return -1;
        }    else {
            return stack.get(top);
        }
    }

    public void print(){
        System.out.print("Stack elements are: ");
        for(int i=0; i<=top; i++){
            System.out.print(stack.get(i) + ",");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        stackImplWithLL stack = new stackImplWithLL();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.top();
        stack.print();
        stack.size();
        stack.pop();
        stack.pop();
        stack.size();
        stack.print();
        stack.top();
        stack.pop();
        stack.print();
        stack.size();
    }
}
