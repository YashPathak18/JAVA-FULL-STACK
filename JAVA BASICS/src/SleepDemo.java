
class SleepThread extends Thread{
    @Override
    public  void run(){
        for(int i=1;i<=5;i++){
            System.out.println(getName()+"----"+i);
            try{
                Thread.sleep(2000);
            }
            catch(InterruptedException e){
                System.out.println("Thread Interrupted");
            }
        }
    }
}

public class SleepDemo {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());
        SleepThread s1= new SleepThread();
        s1.setName("child");
        s1.start();

    }
}
