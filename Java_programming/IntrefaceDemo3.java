interface Demo
{
  int no = 11;     //public static final
  void Display();   //public abstract

}
 class Hello implements Demo
{
   public void Display()
   {
    System.out.println("inside Display");
   }
}
class IntrefaceDemo3
{
    public static void main(String A[])
    { 
        System.out.println(Demo.no);  //public ans static 

        //demo.no = 12                //nois final
        Hello hobj = new Hello();
        hobj.Display();
    }
}