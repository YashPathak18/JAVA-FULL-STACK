package sortingdemo;

import java.util.Comparator;
import java.util.TreeSet;

public class CD {
    public static void main(String[] args) {,
        TreeSet<STD> students=new TreeSet<>();

        students.add(new STD(1,"balu",80));
        students.add(new STD(51,"arjun",60));
        students.add(new STD(58,"arjit",90));
        students.add(new STD(25,"zoya",99));

        System.out.println(students);

        Comparator<STD> byid=(s1,s2) ->s1.id-s2.id;
        Comparator<STD> studentComparator = Comparator.comparing(STD::getName)
                .thenComparing(STD::getId);


    }

}
