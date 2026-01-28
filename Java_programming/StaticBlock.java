class Demo
{
    public int i;
    static public int j = 21;   //class variable
     static
     {
        j = 21;
     }

    public Demo()
    {
        this.i = 11;

    }


  public vid fun()   //instance method
    {
        System.out.println("fun i:"+this.i);
        System.out.println("fun i:"+Demo.j);

    }
      public vid gun()     //class method
    {
        //System.out.println("fun i:"+this.i);       not allowed
        System.out.println("gun i:"+Demo.j);

    }

}

class StaticBlock
{
  public static void main(String A[])
  {   
    Demo.gun();
      System.out.println(Demo.j);
      Demo dobj = new Demo();
      System.out.println(dobj.i);
      dobj.fun();

  }
}