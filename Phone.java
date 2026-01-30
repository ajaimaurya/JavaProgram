class Phone 
{
    public static void main(String[] args) 
    {
        Recharge jio=new JIO();
        System.out.println("Plan Price="+jio.Price());
        Recharge vi=new Vodaphone();
        System.out.println("Plan Price="+vi.Price());
        Recharge bsnl=new BSNL();
        System.out.println("Plan Price="+bsnl.Price());
        Recharge air=new Airtel();
        System.out.println("Plan Price="+air.Price());
    }
}
abstract class Recharge
{
    abstract int Price();
}
class JIO extends Recharge
{
    public int Price()
    {
        return 349;
    }
}
class Vodaphone extends Recharge
{
    public int Price()
    {
        return 365;
    }
}
class BSNL extends Recharge
{
    public int Price()
    {
        return 187;
    }
}
class Airtel extends Recharge
{
    public int Price()
    {
        return 349;
    }
}