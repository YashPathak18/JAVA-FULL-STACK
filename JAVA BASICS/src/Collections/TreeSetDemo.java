package Collections;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        Set<Integer> set=new TreeSet<>();
        set.add(40);
        set.add(410);
        set.add(240);
        set.add(440);
        System.out.println(set);
    }
}
