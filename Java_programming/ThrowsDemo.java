class Demo
{
    public int Division (int No1 ,int No2) throws ArithmeticException
    {
        int ans = 0;
        ans = No1 / No2 ;
        return ans;
    }
}

class ThrowsDemo
{
    public static void main(String A[])
  {  
    Demo obj =new Demo();
    int Ret =0;
    try
    {
       Ret = obj.Division(11,0);
    }
    catch(ArithmeticException aobj)
    {
        System.out.println("Inside catch"+aobj);
    }
    System.out.println("Division is :"+Ret);
  }
    
}