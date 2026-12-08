package Stack;

import java.util.Stack;

public class implementStackGFG
{
    int[] array;
    int top=-1; // pointing where stack is empty, no 0th element.

    public implementStackGFG(int size)
    {
        array = new int[size];
    }

    public void push(int x)
    {
        if(top == array.length - 1)
        {
            System.out.println("Stack is full");
        }
        else
        {
            System.out.println("pushed element is:" + x);
            top++;
            array[top] = x;
        }
    }

    public void pop()
    {
       if(top == -1)
       {
           System.out.println("Stack is empty");
       }
       else
       {
           System.out.println("popped element is:" + array[top]);
           //array[top] = Integer.parseInt(null);
           top--;
       }
    }

    public int peek()
    {
        if(top == -1)
        {
            System.out.println("stack is empty");
            return -1;
        }
        else
        {
            System.out.println("peeked element is:" + array[top]);
            return array[top];
        }
    }

    public boolean isEmpty()
    {
        if(top == -1)
            return true;
        else
            return false;
    }

    public boolean isFull()
    {
        if(top == array.length-1)
            return true;
        else
            return false;
    }

    public static void main(String[] args)
    {
        implementStackGFG impl = new implementStackGFG(1);
        impl.pop();;
        impl.peek();
        boolean isEmpty = impl.isEmpty();
        System.out.println("stack is empty?:"+ isEmpty);
        impl.push(9);
        boolean isFull = impl.isFull();
        System.out.println("stack is full?:" + isFull);
    }
}
