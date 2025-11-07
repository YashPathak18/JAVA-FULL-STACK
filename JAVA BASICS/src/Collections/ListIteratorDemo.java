package Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;
import java.util.List;

public class ListIteratorDemo {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>(Arrays.asList("Java","Python","Devops","DSA"));

        ListIterator<String> li=list.listIterator();
        System.out.println("Forward dir");

        while(li.hasNext())
        {
            String data=li.next();
            System.out.println(data);
            if(data.equals("Python"))
            {
                li.set("React");
            }
        }
        System.out.println("Backward dir");
        while(li.hasPrevious())
        {
            System.out.println(li.previous());
        }
        System.out.println(list);
    }
}
