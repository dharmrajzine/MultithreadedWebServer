package CreateThread;

class CoolingJob implements Runnable{

    private String task;

    CoolingJob(String task){
        this.task = task;
    }

    public void run(){
        System.out.println(task + " is being prepared by "+ Thread.currentThread().getName());
    }
}
public class UsingRunnableInterfaceRestaurant {

    public static void main(String[] args){
        Thread t1 = new Thread(new CoolingJob("Soup"));
        Thread t2 = new Thread(new CoolingJob("Pizza"));
        Thread t3 = new Thread(new CoolingJob("Burger"));

        t1.start();
        t2.start();
        t3.start();
    }
}
