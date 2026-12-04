class shape
{
    void Area()
    {
        System.out.println("Area of SHAPES : ");
    }
    double area( int a)
    {
        return a*a;
    }
    double area(int a,int b)
    {
        return a*b;
    }
}
class Rectangle extends shape
{
    void Area()
    {
        System.out.println("Area of Rectangle :");
    }
}
public class OOP_Lab_Task_1
{
   public  static void main(String[] args)
    {

    shape ob1=new shape();
    shape ob2=new Rectangle();

    ob1.area(10);
    ob1.area(10,20);

    ob2.Area();

        System.out.println("Area of Square is : "+ ob1.area(10));
        System.out.println("Area of Rectangle is :"+ ob1.area(10,20));

    }
}
