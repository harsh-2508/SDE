import java.util.*;



public class first {
    public static void main(String[] args) {
        myThread t1=new myThread();
        t1.start();

        RunnableThread r1=new RunnableThread();
        Thread t2=new Thread(r1);
        t2.start();

        try{
            t1.join();
            t2.join();
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

    }
}

class RunnableThread implements Runnable{
    @Override
    public void run(){
        System.out.println("Thread running... runnable");
    }
}

class myThread extends Thread{
    public void run(){
        String str="Thread has started...";
        System.out.println(str);
    }
}