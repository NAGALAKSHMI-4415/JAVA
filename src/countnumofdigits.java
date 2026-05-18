import java.util.Scanner;

public class countnumofdigits {
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        System.out.println("Enter the value");
        int n= ss.nextInt();
        int count=0;
        while(n!=0)
        {
            n=n/10;
            count++;
        }
        System.out.print("the count is " +count);
    }
}