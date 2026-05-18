import java.util.Scanner;

public class sumofnaturalDowhileLoop {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value");
        int n= sc.nextInt();//n=2
        int i=1;
        int sum=0;
        do {
            sum=sum+i;//0=0+1 ;sum=1
            i++;//incrementing i value;i=2 so sum=1+2=3 "sum=3"
        }
        while(i<=n);//2<=2
        int avg=sum/n;//avg=3/2=1
        System.out.println(avg);//1
        System.out.println(sum);//3


    }
}