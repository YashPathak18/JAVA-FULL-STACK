package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

    public static void main(String[] args) {
        List<Integer> nums=new ArrayList<>();
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(20);
        nums.add(10);
        System.out.println(nums);
        System.out.println(nums.get(3));
        System.out.println(nums.size());

        if(nums.isEmpty())
        {
            System.out.println("List Empty");
        }
        else{
            System.out.println("not empty...");
        }

        nums.add(3,90);
        System.out.println(nums);

        Iterator<Integer> iterator = nums.iterator();
        while(iterator.hasNext())
        {
            int data= iterator.next();
            if(data==30)
            {
               // System.out.println("removing 30");
                iterator.remove();
            }
            else {
                System.out.println(data);
            }
        }
    }
}
