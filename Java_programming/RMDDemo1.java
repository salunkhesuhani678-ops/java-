  
class Base
{
 public int i ,j ;
 
}
class Derived extends Base
{
public int x;

}  

class RMDDemo1
{


public static void main(String A[])
{
    Base bp1 = new Base ();
    Derived bp1 = new Derived();
    Base bp2 = new Derived();
    Derived bp2 = new Base ();
}
}
