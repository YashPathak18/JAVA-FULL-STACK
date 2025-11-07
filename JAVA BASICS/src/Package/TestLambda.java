package Package;

public class TestLambda {
    public static void main(String[] args) {
       /* Lambda t =new Lambda();
        t.start();
        */

        Runnable task = ()->{
            for(int i=0;i<=5;i++)
            {
                System.out.println("hrllo");
            }
        };
        new Thread(task).start();
        for(int i=0;i<5;i++)
        {
            System.out.println("main...");
        }
    }
}
