
import java.util.*;

class ExceptionDemo3
{
    public static void main(String A [])
    {
        Scanner sobj = new Scanner(System.in);

        int iNO1 =0,iNO2 =0, iAns = 0;
        
        System.out.println("Enter first number:");
        iNO1 = sobj.nextInt();

        System.out.println("Enter second number:");
        iNO2 = sobj.nextInt();
        
        iAns = iNO1 / iNO2;
        System.out.println("division is :"+iAns);

    }
}