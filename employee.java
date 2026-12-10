package day1;
import java.util.*;
public class employee
{
    int empid;
    String name;
    double salary;
    public double calculateHRA()
    {
        return 0.2*salary;
    }
    public double calculateDA()
    {
        return 0.1*salary;
    }
    public double totalsal()
    {
        return salary+ calculateDA() + calculateHRA();
    }
    public void display()
    {
        System.out.println("Base Salary: "+salary);
        System.out.println("HRA Salary: "+ calculateHRA());
        System.out.println("DA Salary: "+calculateDA());
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        employee obj1=new employee();
        employee obj2=new employee();
        //employee 1
        System.out.println("Enter EMPID: ");
        obj1.empid=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Name: ");
        obj1.name=sc.nextLine();
        System.out.println("Enter salary: ");
        obj1.salary=sc.nextDouble();
        obj1.display();
        //employee 2
        System.out.println("Enter EMPID: ");
        obj2.empid=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Name: ");
        obj2.name=sc.nextLine();
        System.out.println("Enter salary: ");
        obj2.salary=sc.nextDouble();
        obj2.display();
    }
}