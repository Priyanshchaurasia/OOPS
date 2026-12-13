public class main
{
    public static void main(String args[])
    {
        bankencaps obj=new bankencaps("priyansh",109);
        System.out.println();
        obj.getNamer();
        obj.getBalancer();
        obj.deposit(500);
        obj.getBalancer();
        obj.withdraw(699);
        obj.getBalancer();
        obj.withdraw(400);
        obj.getBalancer();
    }
}