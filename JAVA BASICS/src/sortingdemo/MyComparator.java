package sortingdemo;

import java.util.Comparator;

public class MyComparator implements Comparator<STD> {


    @Override
    public int compare(STD o1, STD o2) {
        return o1.name.compareTo(o2.name);   //string class method this is comparable implemenation
    }
}
