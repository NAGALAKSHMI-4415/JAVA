import java.util.Scanner;

public class Factorialofanum {
    public static void main(String[] args) {
        Scanner ff=new Scanner(System.in);
        System.out.println("Enter a value");
        int n= ff.nextInt();
        int factorial=1;
        for(int i=1;i<=n;i++)
        {
            factorial*=i;
        }
        System.out.println(factorial);

    }
}