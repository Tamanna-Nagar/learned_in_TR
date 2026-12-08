package ThreadProgram;

public class ProducerThread implements Runnable{
    sharedResource resource;
    public ProducerThread(sharedResource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        //resource.produceData();
    }
}
