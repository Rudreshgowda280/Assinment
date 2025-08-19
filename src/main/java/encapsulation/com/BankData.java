package encapsulation.com;

public class BankData {
    public static void main(String[] args) {

        Bank b=new Bank("Rudresh",5000.00);
        System.out.println(b.getName());
        System.out.println("Balance is :"+b.getBalance());
        b.setName("Rudresh Gowda");
        System.out.println("Account holder name :"+b.getName());



    }
}

class Bank
{
    private String name;
    private double balance;

    public Bank(String name,double balance)
    {
        this.name=name;
        this.balance=balance;
    }

    public String getName()

    {
        return name;
    }

    public double getBalance()
    {
        return balance;
    }

    public void setName(String name)
    {
        this.name=name;
    }
}
