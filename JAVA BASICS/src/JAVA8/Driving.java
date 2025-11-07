package JAVA8;

public class Driving {
    public static  void main(String[] args) {
            BankAccount account = new BankAccount();

            Runnable t1=()->account.withdraw("wife",500);
            Runnable t2=()->account.withdraw("papa",500);

            new Thread(t1).start();
            new Thread(t2).start();

    }
}
