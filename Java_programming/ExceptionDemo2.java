import java.util.*;

class ExceptionDemo2
{
    public static void main(String A [])
    {
        Scanner sobj = new Scanner(System.in);

        int iNO1 =0 ,iNO2 =0,
         float fAns = 0.0;
        
        System.out.println("Enter first number:");
        iNO1 = sobj.nextInt();

        System.out.println("Enter second number:");
        iNO2 = sobj.nextInt();
        
        fAns = (float)iNO1 / (float)iNO2;
        System.out.println("division is :"+fAns);

    }
}