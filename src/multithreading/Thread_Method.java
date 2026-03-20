package multithreading;

import java.nio.channels.ScatteringByteChannel;

public class Thread_Method {
    static class Mythread extends Thread {
        public void run() {
            while (true){
                System.out.println("Hi");
            }
//            Interrupt Method
//            try {
//                Thread.sleep(100);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }

            //Yield Method
//            for(int i=0;i<5;i++) {
//                System.out.println(Thread.currentThread().getName() + "is running");
//                Thread.yield();
//            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Mythread t1=new Mythread();
        Mythread t2=new Mythread();
        t1.setDaemon(true);
        t1.start();
        System.out.println("Done");
        //t2.start(); ->JVM WIll wait for this t2 thread to get over because it is not a daemon
        //t.interrupt();
    }
}
