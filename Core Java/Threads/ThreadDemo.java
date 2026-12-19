package Threads;

class MyThread extends Thread{
    public  void run(){
        for(int i=0;i<5;i++){
            System.out.println(Thread.currentThread().getName()+" " + i);
        }
    }
}
class MyThread1 implements Runnable{
    @Override
    public void run(){
        System.out.println("welcome thread concept");
        System.out.println("current thread is:"+ Thread.currentThread().getName());
    }
}
public class ThreadDemo {
    public static void main(String[] args) {
        MyThread1 mt1 = new MyThread1();
        Thread t1 = new Thread(mt1,"ram");
        Thread t2 = new Thread(mt1,"sam");
        t1.start();
        //Thread.sleep(1000); // static method used to wait a particular thread for specific time.
        t2.start();






        // // create new thread using new keyword
        // MyThread t1 = new MyThread();
        // MyThread t2 = new MyThread();
        // t1.setName("first");
        // t2.setName("second");
        // //to print the current state
        // System.out.println(t1.getState());
        // // to start the thread
        // t1.start();
        // t2.start();
        // System.out.println(t1.getState());

        
    }
}
