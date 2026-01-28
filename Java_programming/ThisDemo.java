class Demo 
{
    public int i;
    public static int j;
    static
    {
        j=21;
    }
    public Demo()
    {
         System.out.println("inside Default");
         this.i=11;                               //1use
    }
    public Demo(int a)
   {
        this();                                  //2use
        System.out.println("inside paramiterise");
        
    }
    public void Display()
    {
        System.out.println("inside Display"+this);    //3use
    }
}
class ThisDemo
{
    public static void main(String A[])
    {
        Demo dobj = new Demo(51);
        dobj.Display();
    }
}