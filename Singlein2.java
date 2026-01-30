class Vechicle
{
    void Run()
    {
        System.out.println("Vechicle is Running");
    }
}
class Car extends Vechicle
{
    void Show()
    {
        System.out.println("Car is a type of Vechicle");
    }
}
class singlein2
{
    public static void main(String[] args) 
    {
        Car car=new Car();
        car.Run();
        car.Show();
    }    
}

