class Demo
{
    public int i;
    static public int j = 21;   //class variable
     static
     { 
        System.out.println("Inside static block");
        j = 21;
     }

     {
        System.out.println("Inside initializer blocks");
     }

    public Demo()
    {
        System.out.println("Inside static constructor");
        this.i = 11;
        
    }

}
  class BlocksX
{
  public static void main(String A[])
  {   
    System.out.println("Inside main");
    Demo dobj1 =new Demo();
    Demo dobj2 =new Demo();
    Demo dobj3 =new Demo();

  }
}