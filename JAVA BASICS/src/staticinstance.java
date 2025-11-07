public class staticinstance {
    String name = "Yash";
    int age = 20;
    static String course ="Java";

    public static void main(String[]args) {
            staticinstance s = new staticinstance();
            System.out.println("Name:"+s.name);
            System.out.println("Course:"+ staticinstance.course);
            s.name="Ashwani";
            s.course="DSA";

            System.out.println("NAMe:"+s.name);
            staticinstance s1 = new staticinstance();
            System.out.println("Name:"+s1.name);
            System.out.println("COURSE:"+s1.course);
            s1.course="SQL";
            
            System.out.println("Name:"+s1.name);
            System.out.println("Course:"+s1.course);


    }
}
