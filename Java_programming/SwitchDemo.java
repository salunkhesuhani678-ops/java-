import java.util.Scanner;
class SwitchDemo
{
    public static void main (String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int iStd= 0;

        System.out.println("enter your age:");
        iStd = sobj.nextInt();

         switch(iStd)
         {
            case 1: 

               System.out.println("exam at 9 Am");
               break;

           case 2:

               System.out.println("exam at 10 Am");
               break;
         
           case 3: 

               System.out.println("exam at 11 Am");
               break;

           case 4:

               System.out.println("exam at 12 NOON");
               break;

           default:
                System.out.println("Invalid standard");

         }

    }

}        