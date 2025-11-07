package ExecutorService;

public class CertificationSender implements Runnable {

    private final String stdname;
    public CertificationSender(String stdname){
        this.stdname=stdname;
    }

    @Override
    public void run() {

        System.out.println("sending certificate to "+stdname+"by thread"+Thread.currentThread().getName());
        try{
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("certificate sent to "+stdname+"by thread"+Thread.currentThread().getName());
    }
}
