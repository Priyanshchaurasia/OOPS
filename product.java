package day1;
import java.util.*;
public class product
{
    int productid;
    String productname;
    double price;
    int quantity;
    public product(int id,String name,double price,int quantity)
    {
        this.productid=id;    
        this.productname=name;
        this.price=price;
        this.quantity=quantity;
    }
    public void displayProduct()
    {
        System.out.println("Name : "+productname);
        System.out.println("ID : "+productid);
        System.out.println("Price : "+price);
        System.out.println("Quantity : "+quantity);
    }
}