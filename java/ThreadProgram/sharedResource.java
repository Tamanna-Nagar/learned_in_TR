package ThreadProgram;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadPoolExecutor;

public class sharedResource {
    Queue<Integer> sharedQueue = new LinkedList<>();
    int size;
    public sharedResource(int size){
        this.size = size;
    }




    public synchronized void produceData(int data){
        while(this.sharedQueue.size() == this.size)
        {
            try{ wait();}
            catch (Exception e){}
            System.out.println("Waiting ");
        }
        System.out.println("New element Produced: " + data);
        this.sharedQueue.add(data);
        sharedQueue.stream().forEach(System.out::println);
        notifyAll();
    }
    public synchronized void consumeData(int data) {
        System.out.println("Inside Consumed: " + this.sharedQueue.size());
        while(this.sharedQueue.isEmpty()){
            try{ wait();}
            catch (Exception e){}
        }
        System.out.println("Consumed: " + this.sharedQueue.peek());
        this.sharedQueue.remove(data);
        notifyAll();
    }
}
