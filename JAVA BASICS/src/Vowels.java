public class Vowels {
    public static void main (String[]rgs) {
        String s1 = "ashwani";
        int v = 0, c = 0;

        for (char c1 : s1.toCharArray()) {
            if ("aeiou".indexOf(c1) != -1) {
                v++;
            } else {
                c++;
            }
        }

        System.out.println("Vowels count= "+v);
        System.out.println("Consonant count= "+c);
    }
}
