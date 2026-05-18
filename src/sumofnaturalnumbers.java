import java.util.Scanner;

public class sumofnaturalnumbers {
    public static void main(String[] args) {
        Scanner n=new Scanner(System.in);
        System.out.println("Enter a value");
        int num= n.nextInt();
        int i=1;
        int sum=0;
        while(i<=num)
        {
            sum=sum+i;
            i++;
        }
        System.out.println("sum is "+sum);
        int avg=sum/num;
        System.out.println("avg "+avg);
    }
}