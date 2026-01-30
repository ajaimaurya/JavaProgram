class ABC
{
    int id=2345;
}
class XYZ
{
    int id =6545;
    System.out.println("ID="+id);
    System.out.println("ID="+super.id);
}
class Demo 
{
    public static void main(String[] args) 
    {
    XYZ xyz=new XYZ();

    }
}