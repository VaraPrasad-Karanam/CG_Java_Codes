package Threads;

public class TestMultiThreading1 {
    public static void main(String[] args) {
        // System.out.println("Hi everyone");
        // System.out.println(Thread.activeCount());
        // System.out.println(Thread.currentThread().getName());
        // System.out.println(Thread.currentThread().getId()); // may be any number.
        // System.out.println(Thread.currentThread().getPriority());
        // Thread t1 = new Thread();
        // Thread t2 = new Thread();
        // Thread t3 = new Thread();
        // Thread t4 = new Thread();
        // t1.start();
        // t2.start();
        // t3.start();
        // t4.start();
        Employee e1 = new Employee("T1");
        e1.start();
        Manager m1 = new Manager();
        m1.start();
        Runnable s1 = new Student();
        Thread t1 = new Thread(s1,"T3");
        System.out.println(t1.getState());
        t1.start();
        System.out.println(t1.getState());

        //System.out.println(Thread.activeCount());

    }
}
class Employee extends Thread{
    public Employee(String tName){
        super(tName);
    }
    @Override
    public void run(){
        System.out.println("hello"+ Thread.currentThread().getName()+"->"+Thread.currentThread().getId());
    }
}
class Manager extends Thread{
    @Override
    public void run(){
        System.out.println("hi"+Thread.currentThread().getName()+"->"+Thread.currentThread().getId());
    }
}
class Student implements Runnable{

    @Override
    public void run(){
        System.out.println("runnable thread"+Thread.currentThread().getName());
    }
}

// remaining two more ways like using anonymous classes and lambda expressions.
// t1.join() makes the before one to complete and join with others.
// t1.sleep(10000) makes the thread to wait for 10sec after its completion to start the new thread.

//Thread life cycle:
// 0 - new
// 1 - Running
// 2 - BLocked
// 3 - waiting (join)
// 4 - Timed waiting (Specific time/sleep)
// 5 - Terminated.. we can't start the dead thread again.