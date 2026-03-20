package multithreading.executorFramework;

// Multithreading
public class Thread_Main {
    public static long fac(int n){
        try{
            Thread.sleep(1000);
        }
        catch (Exception e){
            throw new RuntimeException(e);
        }
        long result=1;
        for (int i=1;i<=n;i++)
            result*=i;
        return result;
    }
    public static void main(String[] args) {
        long startime=System.currentTimeMillis();
        Thread[] th=new Thread[9];
        for (int i=1;i<10;i++){
            int finali=i;
            th[i-1]=new Thread(()->{
                long res=fac(finali);
                System.out.println(res);
            });
            th[i-1].start();
        }
        for (Thread thread:th){
            try{
                thread.join();
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }
        System.out.println("Total Time:"+(System.currentTimeMillis()-startime));
    }
}
