public abstract class AbastractClass {

    abstract void disp();
    void output()
    {
        System.out.println("this is a output method of abstract class");
    }
    
}
class DerivedClass extends AbastractClass
{
    public void disp()
    {
        System.out.println("this is disp method");
    }
}
class UseAbstractClass
{
    public static void main(String[] args) {

        AbastractClass obj=new DerivedClass();
        obj.disp();
        obj.output();
        
    }
}

