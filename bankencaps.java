public class bankencaps
{
    private String name;
    private int accno;
    private double balance;
    public bankencaps(String name, int accno)
    {
        this.name=name;
        this.accno=accno;
    }
    public void deposit(double amt)
    {
        if(amt>0.0)
        {
            balance+=amt;
            System.out.println("Deposited successfully");
        }
        else
        {
            System.out.println("Invalid amount entered");
        }
    }
    public void withdraw(double amt)
    {
        if(amt<0.0)
        {
            System.out.println("invalid amount !");
        }
        else if(amt>balance)
        {
            System.out.println("Insufficient Balance");
        }
        else
        {
            balance-=amt;
            System.out.println("Withdrawn successfully");
        }
    }
    public void getNamer()
    {
        System.out.println("Name: "+name);
    }
    public void getBalancer()
    {
        System.out.println("Balance: "+balance);
    }
}
