import java.util.Scanner;

public class Patterns {
    public static void main(String[] args) {
        Scanner pt=new Scanner(System.in);
        System.out.println("Enter the value");
        //int a=1;
        int n= pt.nextInt();              // n=4
        for(int i=1;i<=n;i++)             //i=1;1<=4 -> true(go inside the loop)
        {                                 //i=2;2<=4 -> true
            for(int j=1;j<=i;j++)         //j=1;1<=1 -> true(go inside the loop)
            {                             //j=2;2<=1 -> false(break it and go outside the loop)
                //j=1;1<=2 -> true(same process  continue till it satisfy)

                System.out.print("* ");// *
                //a++;
            }
            System.out.println();
        }

    }
}