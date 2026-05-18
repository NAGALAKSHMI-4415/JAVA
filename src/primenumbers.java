import java.util.Scanner;

public class primenumbers {
    public static void main(String[] args) {
        Scanner pp=new Scanner(System.in);
        System.out.println("Enter the value");
        int n= pp.nextInt();
        boolean temp=true;
        if(n<=2) //9
        {
            temp=false;
        }
        else
        {             //2<=9
            for(int i=2;i<=n;i++)
            {    //9%2=1:1==0-false(has condition not satisfying try again and go to for loop take i has 3 now until condition 0==0
                if(n%i==0)
                {
                    temp=false;
                    break;

                }
            }

        }
        if(temp == true)
        {
            System.out.println(n+ " is prime number");
        }
        else
        {
            System.out.println(n+ " is not prime number");
        }

    }
}