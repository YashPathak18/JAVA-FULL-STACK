
class MyThread1 extends  Thread{
    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName());
    }
}

public class ThreadClass {
    public static void main(String[] args) {

        System.out.println(Thread.currentThread().getName());
        Thread t = Thread.currentThread();
        t.setName("mera thread");
        System.out.println(Thread.currentThread());
        System.out.println(t.getName());

        MyThread1 t1 = new MyThread1();
        t1.start();
       /* t1.setName("Child-Thread");*/
        ;
    }
}
