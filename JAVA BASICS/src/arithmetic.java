import java.io.*;
public class arithmetic {
    public static void main (String[]args){
        int x = 16,y=8;
        System.out.println("Add:"+(x+y));
        System.out.println("Subtract:"+(x-y));
        System.out.println("Multiply:"+(x*y));
        System.out.println("Divide:"+(x/y));
        System.out.println("Modulus:"+(x%y));
        //relational operator
        System.out.println("Is x>y/? "+(x>y));
        //logical operator
        System.out.println(x>y && x<y);
        System.out.println(!(x>y));
        //Assignment operators
        int a = 55;
        a*=2;
        System.out.println(a);
        // ternary operators
        int c = 20, d=10;
        int result=(c>d) ? c:d;
        System.out.println("Result: "+result);
    }
}
