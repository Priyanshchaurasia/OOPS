package day1;

import java.util.*;
public class student
{
    String name;
    int age;
    String department;
    public void display()
    {
        System.out.println("Name "+name);
        System.out.println("Age "+age);
        System.out.println("Department "+department);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        student obj=new student();
        System.out.println("Enter name :");
        obj.name=sc.nextLine();
        System.out.println("Enter age :");
        obj.age=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter department :");
        obj.department=sc.nextLine();
        obj.display();
    }
    
}
