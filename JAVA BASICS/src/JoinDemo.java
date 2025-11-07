
class JoinThread extends  Thread{
    @Override
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("child thread");
        }
    }
}
public class JoinDemo {
    public static void main(String[] args) throws InterruptedException {
        JoinThread j1 = new JoinThread();
        j1.start();
        j1.join();//main- jo execute karega wahi wait karega

        for(int i=0;i<6;i++){
            System.out.println("main thread");
        }

    }
}
