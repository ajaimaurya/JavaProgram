class Computer
{
    void Run()
    {
                System.out.println("Compuer is electronic device");
    }
}
class Laptop extends Computer
{
    void Show()
    {
        System.out.println("Laptop is type of Computer which we can easily hold and travel with it ");
    }
}
public class InheritX 
{
    public static void main(String[] args) 
    {
        Laptop lp=new Laptop();
        lp.Run();
        lp.Show();
    }   
}