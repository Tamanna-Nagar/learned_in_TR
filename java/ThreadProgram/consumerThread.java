package ThreadProgram;

public class consumerThread implements Runnable{

    sharedResource resource;;
    public consumerThread(sharedResource resource){
        this.resource = resource;
    }

    @Override
    public void run() {
        for(int i=1; i<resource.size; i++){
            resource.consumeData(i);
        }
    }
}
