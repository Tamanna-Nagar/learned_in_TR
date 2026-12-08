package Queue;

import java.util.LinkedList;

// removing first front element, so no need to move to start to next element, size auto decrsing. It's not like array.
public class qImplWithLL {
    LinkedList<Integer> queue = new LinkedList<Integer>();
    int start = -1;
    int end = -1;
    int currentSize = 0;

    public void push(int num){
        System.out.println("Pushed element is: " + num);
        if(currentSize == 0){
            queue.add(num);
            start = end = 0;
        }else {
            queue.add(num);
            end = end + 1;
        }
        currentSize = currentSize + 1;
    }

    public void pop(){
        if(currentSize == 0){
            System.out.println("Queue is empty");
        }
        else if(currentSize == 1){
            System.out.println("Popped element is: " + queue.get(0));
            queue.remove(0);
            currentSize = currentSize -1;
            start = end = -1;
            System.out.println("Start: "+ start + " ENd: " + end);
        }
        else {
            System.out.println("Popped element is: " + queue.get(0));
            queue.remove(0);
            currentSize = currentSize -1;
            end = end - 1;
            System.out.println("Start: "+ start + " ENd: " + end);
        }
    }

    public void size(){
        System.out.println("Size of queue is: " + currentSize);
    }

    public void top(){
        if(currentSize == 0){
            System.out.println("Queue is empty");
        }else {
            System.out.println("Top element is: " + queue.get(0));
        }
    }

    public void print(){
        System.out.println("Queue elements are: " + queue);

        /*System.out.print("Queue elements are: ");
        for(int i=0; i<currentSize; i++){
            System.out.print(queue.get(i) + ",");
        }
        System.out.println();*/
    }

    public static void main(String[] args) {
        qImplWithLL queue = new qImplWithLL();
        queue.push(10);
        queue.push(20);
        queue.push(30);
        queue.top();
        queue.print();
        queue.pop();
        queue.top();
        queue.pop();
        queue.size();
        queue.print();
        queue.top();
        queue.pop();
        queue.push(40);
        queue.print();
        queue.push(50);
        queue.size();
        queue.push(60);
        queue.pop();
        queue.print();
    }
}
