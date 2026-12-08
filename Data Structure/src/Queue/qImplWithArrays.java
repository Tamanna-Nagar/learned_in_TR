package Queue;

public class qImplWithArrays {
    int start = -1;
    int end = -1;
    int currentSize = 0;
    int queue[] = new int[3];

    public void push(int num){
        if(currentSize == queue.length) {
            System.out.println("Queue is full for element: " + num);
        }
        else if(currentSize == 0)
        {
            System.out.println("Pushed element is: " + num);
            start = end = 0;
            queue[end] = num;
            currentSize = currentSize + 1;
        }
        else {
            System.out.println("Pushed element is: " + num);
            end = (end + 1) % queue.length;
            queue[end] = num;
            currentSize = currentSize + 1;
        }
    }

    public void pop(){
        if(start == -1){
            System.out.println("Queue is empty");
        }else if(currentSize == 1){
            System.out.println("Popped element is: " + queue[start]);
            start = end = -1;
            currentSize = currentSize - 1;
        }
        else {
            System.out.println("Popped element is: " + queue[start]);
            start = (start + 1) % queue.length;
            currentSize = currentSize - 1;
        }
    }

    public int top() {
        if(currentSize == 0){
            System.out.println("Queue is empty");
            return -1;
        }else {
            System.out.println("Top element is: " + queue[start]);
            return queue[start];
        }
    }

    public int size(){
        System.out.println("Size of queue is: " + currentSize);
        return currentSize;
    }

    // WRONG CODE
    public void print(){
        /*System.out.println("Queue elements are: ");
        System.out.println("Start: " + start + " End: " + end + " CurrentSize: " + currentSize);
        for(int i=start; i<currentSize; i++){
            System.out.print(queue[i] + ",");
        }
        for (int i=0; i<=end; i++){
            System.out.print(queue[i] + ",");
        }
        System.out.println();*/
    }

    public static void main(String[] args) {
        qImplWithArrays queue = new qImplWithArrays();
        queue.push(10);
        queue.push(20);
        queue.push(30);
        queue.print();
        queue.pop();
        queue.size();
        queue.print();
        queue.top();
        queue.pop();
        queue.print();
        queue.push(40);
        queue.push(50);
        queue.push(60);
        queue.push(70);
        queue.print();
        queue.top();
    }
}
