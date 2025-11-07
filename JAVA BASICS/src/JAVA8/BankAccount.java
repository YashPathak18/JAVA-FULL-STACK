package JAVA8;


import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private int bal=1000;

    private  final ReentrantLock rl =new ReentrantLock();

    public  void withdraw(String threadName, int amount)
    {
        System.out.println(threadName + " is trying to withdraw "+amount);
        rl.lock();
        try{
            System.out.println(threadName + " acquired lock");
            if(bal>=amount)
            {
                Thread.sleep(1000);
                bal=bal-amount;
                System.out.println("withdrawn: " + amount + " | remaining: " + bal);
            }
            else {
                System.out.println("Insufficient balance");
            }
        }
        catch (InterruptedException e){
              throw new RuntimeException(e);

        }
        finally {
            rl.unlock();
        }
    }
}
