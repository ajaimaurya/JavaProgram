public class UseAbstractclass2 {
    public static void main(String[] args) {
        Bank bank=new SBI();
        System.out.println("Interst rate of sbi bank="+bank.getInterst());

        
        
    }
}
abstract class Bank
{
    abstract double getInterst();
}
class SBI extends Bank
{
    public double getInterst()
    {
        return 4.5;
    }
}
class PNB extends Bank
{
    public  double getInterst()
    {
        return 3.5;
    }
}
class ICICI extends Bank
{
    public double getInterst()
    {
        return 5.0;
    }
}