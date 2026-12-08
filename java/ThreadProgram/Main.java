package ThreadProgram;

public class Main {
    public static void main(String[] args) {
        sharedResource resource = new sharedResource(5);

        Thread producer = new Thread(()->{
            for(int i=1; i<resource.size; i++){
                resource.produceData(i);
            }
        });
        Thread consumer = new Thread(new consumerThread(resource));

        consumer.start();
        producer.start();

    }
}
