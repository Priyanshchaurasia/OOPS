package day1;
import java.util.*;
public class book
{
    String title,author;
    int isbn;
    boolean isAvailable=true;
    public void borrowbook()
    {
        if(isAvailable==true)
        {
            isAvailable=false;
            System.out.println("Book Borrowed");
        }
        else
        {
            System.out.println("Book already borrowed !");
        }
    }
    public void returnbook()
    {
        
        if(isAvailable==true)
        {
            System.out.println("Book cannot be returned already available !");
        }
        else 
        {
            isAvailable=true;
        }
    }
    public void display()
    {
        System.out.println("Title : "+title + " Author: "+author+" ISBN: "+isbn+" status: " +isAvailable);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        book obj1=new book();
        book obj2=new book();
        //book1
        System.out.println("Enter Title: ");
        obj1.title=sc.nextLine();
        System.out.println("Enter author: ");
        obj1.author=sc.nextLine();
        System.out.println("Enter isbn code: ");
        obj1.isbn=sc.nextInt();
        sc.nextLine();
        obj1.borrowbook();
        obj1.borrowbook();
        
        //book 2
        System.out.println("Enter Title: ");
        obj2.title=sc.nextLine();
        System.out.println("Enter author: ");
        obj2.author=sc.nextLine();
        System.out.println("Enter isbn code: ");
        obj2.isbn=sc.nextInt();
        obj2.borrowbook();
        obj2.display();
        
    }
    
}