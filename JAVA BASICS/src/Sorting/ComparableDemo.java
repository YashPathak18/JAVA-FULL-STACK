package Sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ComparableDemo {
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(55);
        al.add(5);
        al.add(99);
        al.add(9);
        al.add(1);

        Collections.sort(al);
        System.out.println(al);

        ArrayList<StudentCustom> arrayList=new ArrayList<StudentCustom>();
        StudentCustom s1=new StudentCustom(111,"raj");
        StudentCustom s2=new StudentCustom(55,"rahul");
        StudentCustom s3=new StudentCustom(88,"vinay");
        arrayList.add(s1);
        arrayList.add(s2);
        arrayList.add(s3);
        System.out.println(arrayList);

        Collections.sort(arrayList);
        System.out.println(arrayList);


        ArrayList<ComparatorDemo> emp=new ArrayList<>();
        ComparatorDemo e1=new ComparatorDemo(11,"raj","IT");
        ComparatorDemo e2=new ComparatorDemo(1,"raj","IT");
        ComparatorDemo e3=new ComparatorDemo(111,"raj","IT");

        emp.add(e1);
        emp.add(e2);
        emp.add(e3);
        System.out.println(emp);
        Collections.sort(emp,new ComparatorDemo());
        System.out.println(emp);


    }
}
