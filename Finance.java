class Bank
{
    
    int getintrest()
    {
        return 0;
    }
}
class SBI extends Bank 
{
    
    @Override int getintrest()
    {
        return 4;
    }
}
class ICICI extends Bank
{
    
    @Override int getintrest()
    {
        return 6;
    }
}
class Finance 
{
    public static void main(String[] args)
    {
        SBI sbi = new SBI();
        System.out.println("Intrest rate="+sbi.getintrest());
        ICICI icici = new ICICI();
        System.out.println("Intrest rate="+icici.getintrest());
    }    
}