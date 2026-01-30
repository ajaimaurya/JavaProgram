class circle
{
    int r;
    int area;
    circle()
    {
        r=44;
        area=r*r*22/7;
        System.out.println("Area="+area);

    }
}
class shape 
{
    public static void main(String[] args) 
    {
        circle cr =new circle();
    }    
}