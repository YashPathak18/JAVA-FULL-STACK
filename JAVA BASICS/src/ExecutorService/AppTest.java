package ExecutorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AppTest {
    public static void main(String[] args) {
        ExecutorService service= Executors.newFixedThreadPool(8);
        String []studentList={
                "a","b","c","d","e","f","g","i","j","k","l","m","n","o","p","q",
                "r","s","t","u","v"
        };
        for(String student:studentList){
            CertificationSender task = new CertificationSender(student);
            service.submit(task);
        }
        service.shutdown();

        
    }

}
