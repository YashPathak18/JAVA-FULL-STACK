package JAVA8;

@FunctionalInterface
public interface Demo {

    int add(int a,int b);

    default  void m1()
    {
        System.out.println("hello");
    }
}
 /*class child extends Demo{

     @Override
     public int add(int a, int b) {
         return 0;
     }
 }*/
     //AFTER JAVA 1.8
 class Drivers{
         public static void main(String[] args) {
             Demo oper=(a,b)->a+b;
             System.out.println(oper.add(5,5));
         }
     }

