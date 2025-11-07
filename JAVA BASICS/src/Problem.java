class Addition{
    int sum=0;
    synchronized   void add(int value){
        sum=sum+value;
    }
}
class MyThread4 extends Thread{

    Addition add;
    MyThread4(Addition add){
        this.add=add;
    }
    @Override
    public void run(){
        for(int i=0;i<=1000;i++){
            add.add(1);
        }
    }

}

class MyThread5 extends Thread{

    Addition add;
    MyThread5(Addition add){
        this.add=add;
    }
    @Override
    public void run(){
        for(int i=0;i<=1000;i++){
            add.add(1);
        }
    }

}
public class Problem {
    public static void main(String[] args) throws InterruptedException {
        Addition additon = new Addition();
        MyThread4 t1 = new MyThread4(additon);
        MyThread5 t2 = new MyThread5(additon);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("final sum: "+additon.sum);

    }
}
