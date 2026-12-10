package day1;
import java.util.*;
public class rectangle
{
    double area,perimeter;
    double length;
    double breadth;
    public void area()
    {
        area=length*breadth;
    }
    public void peri()
    {
        perimeter=2*(length+breadth);
    }
    public void display()
    {
        System.out.println("Area :"+area);
        System.out.println("Perimeter :"+perimeter);
    }
    public static void main(String args[])
    {
        rectangle obj=new rectangle();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length :");
        obj.length=sc.nextDouble();
        System.out.println("Enter breadth :");
        obj.breadth=sc.nextDouble();
        obj.area();
        obj.peri();
        obj.display();
    }
}