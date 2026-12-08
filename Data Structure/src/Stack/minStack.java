package Stack;
import java.util.Stack;

// Approach 1: Using a stack to keep track of the minimum value
// This approach uses a stack to keep track of the minimum value at each level of the stack.
// The stack stores pairs of values, where each pair contains the current value and the minimum value at that level.
// TC O(1) for push, pop, and getMin operations
// SC O(2N) for the stack
class pair{
    int value;
    int min;
    pair(int value, int min){
        this.value = value;
        this.min = min;
    }
}
public class minStack {
    public Stack<pair> stack = new Stack<pair>();
    public int min;

    public void push(int value){
        if(stack.isEmpty()){
            stack.push(new pair(value, value));
        }
        else {
            stack.push(new pair(value, Math.min(value, stack.peek().min)));
        }
    }

    public int getMin(){
        System.out.println("Current min: "+stack.peek().min);
        return stack.peek().min;
    }

    public int top(){
        return stack.peek().value;
    }

    public void pop(){
        stack.pop();
    }

    public static void main(String[] args) {
        minStack ms = new minStack();
        System.out.println("minStack: ");
        ms.push(2);
        ms.push(3);
        ms.push(1);
        ms.push(4);
        ms.top();
        ms.getMin();
        ms.pop();
        ms.getMin();
        ms.pop();
        ms.pop();
        ms.getMin();
    }
}

// Approach 2: Using two stacks to keep track of the minimum value
// get a value which is going to replace minimum , then do not store that value in stack instead insert modified new value :- 2*val - prev min = new val.
// And replace the minimum with the actual value. Which is also the current top.
// Note: whenever you modify the minimum is your top value.

class minstack{
    public Stack<Integer> stack = new Stack<>();
    int min = Integer.MAX_VALUE;

    public void push(int value){
        if(stack.isEmpty())
        {
            stack.push(value);
            min = value;
        }
        else
        {
            if(value > min) stack.push(value); // minimum doesn't get modified.
            else {
                stack.push(2*value - min);
                min = value;
            }
        }
    }
    public void pup(){
        if(stack.isEmpty()) return;
        else {
            int n = stack.peek();
            stack.pop();
            if(n < min) // modified value
            {
                min = 2*min - n; // get the previous minimum
            }
        }
    }

    public int top(){
        if (stack.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        else {
            int n = stack.peek();
            if( min < n ) return n;
            else return min;
        }
    }

    public int getMin(){
        return min;
    }

    public static void main(String[] args) {
        minstack stack = new minstack();

        System.out.println("minStack: ");

        stack.push(3);
        stack.push(1);
        stack.push(4);
        stack.push(2);
        System.out.println("Top element: " + stack.top());
        System.out.println("Minimum element: " + stack.getMin());
        stack.pup();
        System.out.println("Top element after pop: " + stack.top());
        System.out.println("Minimum element after pop: " + stack.getMin());
        stack.pup();
        System.out.println("Top element after pop: " + stack.top());
        System.out.println("Minimum element after pop: " + stack.getMin());
        stack.pup();
        System.out.println("Top element after pop: " + stack.top());
        System.out.println("Minimum element after pop: " + stack.getMin());
        stack.pup();

    }
}

class MinStack
{
    public Stack<Integer> stack = new Stack<>();
    public Stack<Integer> minStack = new Stack<>();

    public MinStack()
    {

    }

    public void push(int value)
    {
        stack.push(value);
        if(minStack.isEmpty() || minStack.peek() >= value)
        {
            minStack.push(value);
        }
    }

    public void pop()
    {
        if(!stack.isEmpty())
        {
            if(!minStack.isEmpty() && (stack.peek().equals(minStack.peek())))
                minStack.pop();
            stack.pop();
        }
    }

    public Integer top()
    {
        if(!stack.isEmpty())
            return stack.peek();
        else
            return null;
    }

    public Integer getMin() {
        if(!minStack.isEmpty())
            return minStack.peek();
        else
            return null;
    }

    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println(minStack.getMin()); // return -3
        minStack.pop();
        System.out.println(minStack.top());    // return 0
        System.out.println(minStack.getMin()); // return -2
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */

