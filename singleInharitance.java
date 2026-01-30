class Parent
{
    void displayParent()
    {
        System.out.println("This is a Parent class");
    }
}
class Child extends Parent
{
    void displayChild()
    {
        System.out.println("This is child class");
    }
}
class singleInharitance 
{
    public static void main(String[] args) 
    {
        Child ch = new Child();
        ch.displayParent();
        ch.displayParent();
    }    
}
