package sortingdemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NumberTest {
    public static void main(String[] args) {
        List<NumberDemo> al=new ArrayList<>();
        al.add(new NumberDemo(5));
        al.add(new NumberDemo(40));
        al.add(new NumberDemo(1));
        System.out.println(al);

        Collections.sort(al);
        System.out.println(al);
    }
}
