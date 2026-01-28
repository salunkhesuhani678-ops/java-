import java.util.Scanner;
class SelectionDemo
{
    public static void main (String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int iNo = 0;

        System.out.println("enter your age:");
        iNo = sobj.nextInt();

        if(iNo >= 18)
        {
            System.out.println("you can vote");

        }
        else

        {
            System.out.println("you cant vote");

        }

    
    }
}        