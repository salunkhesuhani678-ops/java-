pureDemo3 class Base
{
   public int i ,j ;
  
 public int Addition(int a,int b)
 {
     return a+b;
 }
 
}

class Derived extends Base
{  
   public int substraction(int a,int b)
   {
    return a-b ;
   }
   public int Multiplication(int a,int b)
   {
    return a*b ;
   }
   

}
class pureDemo3
{

 public static void main(String A[])
{
   
    Base bp = new Base();  
    int iRet = 0;
    iRet = bp.Addition(11,10);
    Systeam.out.println(iRet);
    iRet = bp.substraction(11,10);
     Systeam.out.println(iRet);
    iRet = bp.Multiplication(11,10);
    
  
}
}