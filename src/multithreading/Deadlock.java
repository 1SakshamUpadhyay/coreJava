package multithreading;

class Pen{
    public synchronized void writewithpenandpaper(Paper p){
        System.out.println(Thread.currentThread().getName()+" is using pen "+this+" and trying");
        p.finishwriting();
    }
    public synchronized void finishwriting(){
        System.out.println(Thread.currentThread().getName()+" is finished using pen "+this);
    }
}
class Paper{
    public synchronized void writewithpaperandpen(Pen pe){
        System.out.println(Thread.currentThread().getName()+" is using paper "+this+" and trying");
        pe.finishwriting();
    }
    public synchronized void finishwriting(){
        System.out.println(Thread.currentThread().getName()+" is finished using paper "+this);
    }
}
class Task1 implements Runnable{
    private Pen pen;
    private Paper paper;
    public Task1(Pen pen,Paper paper){
        this.paper=paper;
        this.pen=pen;
    }
    @Override
    public void run() {
        pen.writewithpenandpaper(paper);
    }
}
class Task2 implements Runnable{
    private Pen pen;
    private Paper paper;
    public Task2(Pen pen,Paper paper){
        this.paper=paper;
        this.pen=pen;
    }
    @Override
    public void run() {
        synchronized (pen) {
            paper.writewithpaperandpen(pen);
        }
    }
}
public class Deadlock {
    public static void main(String[] args) {
        Paper pa=new Paper();
        Pen pe=new Pen();

        Thread t1=new Thread(new Task1(pe,pa),"Thread 1");
        Thread t2=new Thread(new Task2(pe,pa),"Thread 2");

        t1.start();
        t2.start();
    }
}
