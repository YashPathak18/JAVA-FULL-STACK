package Collections;

import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> list=new LinkedList<>();
        list.add("raj");
        list.add("ram");
        list.add("raju");
        list.add("sham");
        list.add("kevin");

        String first=list.getFirst();
        String last=list.getLast();

        System.out.println("First element: "+first);
        System.out.println("Last element: "+last);



    }
}
