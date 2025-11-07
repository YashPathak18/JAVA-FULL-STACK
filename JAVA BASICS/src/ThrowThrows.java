package trhowDemo;

public class ThrowThrows {
    public static void main(String[] args) {
        try{
            checAgeCal(90);
        }
        catch (Exception e)
        {
            System.out.println("check failed : "+e.getMessage());
        }

    }

    public static void checAgeCal(int age) throws Exception
    {
        if(age<0)
        {
            throw new Exception("Age cannot be negative");
        }
        else if (age<18) {

           throw new Exception("you are underage");
        }
    }
}
