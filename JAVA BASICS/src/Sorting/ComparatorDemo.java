package Sorting;

import java.util.Comparator;

public class ComparatorDemo implements Comparator {
    int id;
    String name;
    String dept;

    public ComparatorDemo(int id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }

    public ComparatorDemo(){

    }

    @Override
    public int compare(Object o1, Object o2) {
        ComparatorDemo e1=(ComparatorDemo) o1;
        ComparatorDemo e2=(ComparatorDemo) o2;
        return e1.id-e2.id;    //+,-,0 three types of output
    }

    @Override
    public String toString() {
        return "ComparatorDemo{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dept=" + dept +
                '}';
    }
}
