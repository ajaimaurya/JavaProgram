interface Bank
{
    float intrest();
}
class SBI implements Bank 
{
   
   public float intrest() 
   {
      return 9.15F;
   }
}
class PNB implements Bank 
{
   public float intrest() 
   {
      return 9.7F;
   }
}
class HDFC implements Bank 
{
   public float intrest() 
   {
      return 8.7F;
   }
}
public class Mainx 
{
    public static void main(String[] args) 
    {
        Bank b;
        b=new SBI();
        System.out.println("SBI Rate of Intrest:"+b.intrest());
         b=new PNB();
        System.out.println("PNB Rate of Intrest:"+b.intrest());
         b=new HDFC();
        System.out.println("HDFC Rate of Intrest:"+b.intrest());

    }    
}