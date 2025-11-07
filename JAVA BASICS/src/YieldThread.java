
class YieldThread1 extends Thread{
    @Override
    public void run(){
        for(int i=1;i<=10;i++) {
            System.out.println(Thread.currentThread().getName()+"---" + i);
            Thread.yield();
        }
    }
}



public class YieldThread {
    public static void main(String[] args) {
        YieldThread1 y1 = new YieldThread1();
        YieldThread1 y2 = new YieldThread1();

        y1.start();
        y2.start();

    }
}
