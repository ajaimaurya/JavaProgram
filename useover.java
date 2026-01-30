class mathmatic
{
    int result(int a,int b)
    {
        return 0;
    }
}
class Addition extends mathmatic
{
    int result(int a , int b)
    {
        return a+b;
    }
}
class Substraction extends mathmatic
{
    int result(int a,int b)
    {
        return a-b;
    }
}
class multiplication extends mathmatic
{
    int result(int a,int b)
    {
        return a*b;
    }
}
class useover 
{
    public static void main(String[] args) 
    {
        Addition add=new Addition();
        System.out.println(add.result(10,20));
        Substraction sub = new Substraction();
        System.out.println(sub.result(30,10));
    }    
}