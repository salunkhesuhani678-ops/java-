  
class Base
{
   public int i ,j ;
   
   public void fun()
 {
    Systeam.out.println("inside Base fun");
 }
   public void gun()
 {
    Systeam.out.println("inside Base gun");
 }
 
   public void sun()
 {
    Systeam.out.println("inside Base sun");
 }
 
   public void bun()
 {
    Systeam.out.println("inside Base bun");
 }
 
 
}

class Derived extends Base
{
public int x;

public void gun()
 {
    Systeam.out.println("inside Derived gun");
 }
 public void run()

 {
    Systeam.out.println("inside Derived sun");
 }
 public void run()

 {
    Systeam.out.println("inside Derived run");
 }
 public void mun()

 {
    Systeam.out.println("inside Derived mun");
 }
 
}  

class RMDDemo1
{

 public static void main(String A[])
{
   
    Base bp = new Derived();  //upcating

    bp.fun();  //base fun
    bp.gun();  //Derivedgun 
    bp.sun();  //Derived sun
    /*bp.run();  //error
    bp.mun();  //error
    */
    bp.bun();  //base bun
    
    


}
}