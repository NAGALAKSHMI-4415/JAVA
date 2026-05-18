import java.util.Scanner;

class bank
{
    int balance=100;
    public void deposit(int amount)
    {
        balance=balance+amount;
        System.out.println(amount+" "+"amount deposited");
        System.out.println("balance is "+" "+balance);
    }
    public void withdraw(int amount)
    {
        if(amount<=balance)
        {
            balance=balance-amount;
            System.out.println(amount+" "+"amount withdraw");
            System.out.println("balance is "+" "+balance);
        }
        else
        {
            System.out.println("insufficient balance");
        }
    }
}

public class Method3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the amount to deposit");
        int a=sc.nextInt();
        bank obj=new bank();
        obj.deposit(a);
        System.out.println("Enter the amount to withdraw");
        int b=sc.nextInt();
        obj.withdraw(b);
    }
}