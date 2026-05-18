import java.util.Scanner;

public class armstrongnum {
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        System.out.println("Enter the value");
        int n= ss.nextInt();
        int sum=0;
        int temp=n;
        while(n>0) //n=153
        // n=15
        // n=1
        {
            int d=n%10;//d=153%10=3
            // d=15%10=5
            // d=1%10=1

            sum=sum+(d*d*d);//sum=0+(3*3*3)=sum=27
            // sum=27+(5*5*5)=27+125=152
            // sum=152+1=153

            n=n/10;//n=153/10=15
            // n=15/10=1
            // n=1/10=0
        }
        if(temp == sum)
        {
            System.out.println("number is armstrong");
        }
        else
        {
            System.out.println("number is not an armstrong");
        }
    }
}