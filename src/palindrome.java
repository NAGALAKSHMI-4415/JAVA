import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner pp = new Scanner(System.in);
        System.out.println("Enter the value");
        int n = pp.nextInt();
        int temp = n;
        int rev = 0;
        while (n != 0)
        {
            int m = n % 10;
            rev = rev * 10 + m;
            n = n / 10;
        }
        if (temp == rev)
        {
            System.out.println("is palindrome");
        }
        else
        {
            System.out.println("is  not palindrome");
        }
    }
}