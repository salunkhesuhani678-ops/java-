class ThreadPrority
{
    public  static void main(String A[])
    {
        System .out.println("Inside main method");
        Thread tobj = Thread.CurrentThread();
        String name = tobj.getName();
        System.out.println("Name of current thread is:"+name);
        int prority = tobj.getPrority();
        System.out.println("prority of current thread is:"+prority);
        tobj = setprority();
        prority = tobj.getPrority();
        System.out.println("prority of current thread is:"+prority);
    }
}