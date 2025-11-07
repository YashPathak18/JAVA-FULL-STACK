import java.util.Scanner;

public class userinput {
    public static void main(String[] args) {

        // SUM OF TWO NUMBERS
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a = sc.nextInt();
        System.out.println("Enter second number: ");
        int b = sc.nextInt();
        System.out.println("Sum of two numbers: " + (a + b));

        //CHECK EVEN OR ODD
        Scanner sc1 = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int c = sc.nextInt();
        if (c % 2 == 0) {
            System.out.println("Number is even");
        }else {
            System.out.println("Number is odd");
        }
    }
}



