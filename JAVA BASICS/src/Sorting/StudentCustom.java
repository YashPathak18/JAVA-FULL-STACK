package Sorting;

public class StudentCustom implements Comparable<StudentCustom>{

    int id;
    String name;


    public StudentCustom(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int compareTo(StudentCustom o) {
        return this.id - o.id;
    }
     /*
      @Override
        public int compareTo(StudentCustom o) {
            return Integer.compare(this.id, o.id);
        };
      */
    @Override
    public String toString() {
        return "StudentCustom{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
