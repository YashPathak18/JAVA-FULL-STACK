import java.sql.SQLOutput;

public class ReverseString {
    public static void main(String[]args){
        String name="abhishek";
        for(int i=0;i<name.length();i++){
            System.out.print(name.charAt(i));
        }
        System.out.println();
        //reverse loop
        for(int i=name.length()-1;i>=0;i--)
        {
            System.out.print(name.charAt(i));
        }
//
         String revString ="";
         System.out.println();
         for(int i=name.length()-1;i>=0;i--) {
             revString += name.charAt(i);
         }
          System.out.print(revString);
 }



}
