package day1;
import java.util.*;
public class bank_system
{
    String accountHolder;
    long accno;
    double initial=10000;
    double balance=initial;
    public void deposit(double amount)
    {
        balance+=amount;
    }
    public void withdraw(double amount)
    {
        balance-=amount;
    }
    public double getBalance()
    {
        return balance;
    }
    public void displayDetails()
    {
        System.out.println("Name :"+ accountHolder);
        System.out.println("Account number :"+accno);
        System.out.println("Balance :"+balance);
    }
    public static void main(String args[])
    {
        bank_system obj=new bank_system();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter holder name :");
        obj.accountHolder=sc.nextLine();
        System.out.println("Enter accno:");
        obj.accno=sc.nextInt();
        System.out.println("Initial balance"+obj.getBalance());
        System.out.println("Enter deposit:");
        int depo=sc.nextInt();
        obj.deposit((long)depo);
        System.out.println("New Balance :"+obj.getBalance());
        System.out.println("Enter amount to withdraw");
        double withh=sc.nextInt();
        if(withh>obj.getBalance())
        {
            System.out.println("Insufficient");                        
        }
        else{
            obj.withdraw(withh);
        }
        obj.displayDetails();
    }
}