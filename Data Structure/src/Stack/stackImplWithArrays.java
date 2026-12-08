package Stack;

public class stackImplWithArrays {
    int top = -1;
    int[] stack = new int[3];

    public void push(int num){
        if(top >= stack.length - 1){
            System.out.println("Stack is full for element: " + num);
        }
        else{
            System.out.println("Pushed element is: " + num);
            top = top + 1;
            stack[top] = num;
        }
    }

    public void pop(){
        if(top == -1){
            System.out.println("Stack is empty");
        }else{
            System.out.println("Popped element is: " + stack[top]);
            top = top - 1;
        }
    }

    public int size(){
        System.out.println("size of stack is: " + (top+1));
        return top + 1;
    }

    public int top(){
        if(top == -1 ){
            System.out.println("Stack is empty");
            return -1;
        }else{
            System.out.println("Top element is: " + stack[top]);
            return stack[top];
        }
    }

    public void print(){
        System.out.print("Stack elements are: ");
        for(int i=0; i<=top; i++){
            System.out.print(stack[i] + ",");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        stackImplWithArrays stack = new stackImplWithArrays();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.print();
        stack.pop();
        stack.size();
        stack.print();
        stack.top();
        stack.pop();
        stack.push(40);
        stack.push(50);
        stack.push(60);
        stack.push(70);
        stack.print();
    }
}
