import java.util.*;

class ExceptionDemo7
{
    public static void main(String A [])
    {
        Scanner sobj = new Scanner(System.in);

        int iNO1 =0,iNO2 =0, iAns = 0;
        
        System.out.println("Enter first number:");
        iNO1 = sobj.nextInt();

        System.out.println("Enter second number:");
        iNO2 = sobj.nextInt();
        try
        { 
            System.out.println("inside try block");
            iAns = iNO1 / iNO2;
        } 
        System.out.println("Hello");     //erroe
        //error due to exception
       
        catch(ArithmeticException aobj)            //specific catch
        {
          System.out.println("inside catch block");
          System.out.println(aobj);  
        } 
        catch(Exception eobj)                     //Generic catch
        {
            System.out.println("inside generic catch");
        }
        finally 
        {
            System.out.println("inside finally block");
        }
        System.out.println("division is :"+iAns);

    }
}