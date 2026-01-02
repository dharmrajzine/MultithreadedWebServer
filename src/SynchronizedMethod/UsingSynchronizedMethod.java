package SynchronizedMethod;

class Counter{
    //shared variable
    private int c = 0;

    //synchronized method to increment counter
    public synchronized void inc(){
        c++;
    }

    //synchronized method to get counter value
    public  synchronized int get(){
        return c;
    }
}
public class UsingSynchronizedMethod {

    public static void main(String[] args){

        //shared resource
        Counter counter = new Counter();

        Thread t1 = new Thread(() -> {
            for(int i = 0; i < 1000; i++)
                counter.inc();
        });

        Thread t2 = new Thread(() -> {
            for(int i = 0; i< 1000;i++)
                counter.inc();
        });

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        }catch (InterruptedException e){
            e.printStackTrace();
        }

        System.out.println("Counter: " +counter.get());
    }
}
