class Product
{
    int id;
    String name;
    int price;
    Product()
    {
        id=456;
        name="Mobile";
        price=33000;        
    }
    Product(int id , String name , int price)
    {
        this.id=id;
        this.name=name;
        this.price=price;
    }
    Product(Product Prt)
    {
        id=Prt.id;
        name=Prt.name;
        price=Prt.price;
    }
    void disp()
    {
        System.out.println("ID="+id);
        System.out.println("NAME="+name);
        System.out.println("PRICE="+price);
    }
}
class Manufacture 
{
    public static void main(String[] args) 
    {
        Product P1 =new Product();
        P1.disp();
        Product P2 = new Product(243,"tv",30000);
        P2.disp();
        Product P3=new Product(P2);
        P3.disp();
        
    }

    
}
