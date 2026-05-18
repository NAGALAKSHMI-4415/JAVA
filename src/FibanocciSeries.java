
import java.util.Scanner;

public class FibanocciSeries {
    public static void main(String[] args) {
        Scanner ff=new Scanner(System.in);
        System.out.println("Enter the value");
        int n= ff.nextInt();//n=5
        int a=0;
        int b=1;
        for(int i=1;i<=n;i++) //i=1;1<=5 -> true
        //i=2;2<=5 -> true
        //i=3;3<=5 -> true
        //i=4;4<=5 -> true
        //i=5;5<=5 -> true
        {
            System.out.println(a+" "); //a=0
            //a=1
            //a=1
            //a=2
            //a=3
            int next=a+b;//a+b = 0+1=1
            //a+b = 1+1=2
            //a+b = 1+2=3
            //a+b = 2+3=5
            //a+b = 3+5=8
            a=b;//0=1=1
            //1
            //2
            //3
            //5
            b=next;//1
            //2
            //3
            //5
            //8
        }
    }
}