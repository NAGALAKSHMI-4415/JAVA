import java.util.Scanner;

public class reversenum {
    public static void main(String[] args) {
        Scanner rr=new Scanner(System.in);
        System.out.println("Enter the value");
        int n= rr.nextInt();
        int rev=0;
        while(n!=0)
        {
            int m=n%10;
            rev=rev*10+m;
            n=n/10;
        }
        System.out.println("reverse is "+rev);
    }
}