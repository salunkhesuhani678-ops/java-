class Demo extends Thread
{
    public void run()
    {
        System.out.println("inside run method");
    }
}

class ThreadUserDefine2
{
    public static void main(String A[])
    {
       System.out.println("inside main thread");
       Demo dobj1= new Demo();
       Demo dobj2= new Demo();

       dobj1.start();
       dobj2.start();
       System.out.println("End of main thread");
       
    

    }
}