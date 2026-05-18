import java.util.Scanner;

public class largestofthreenum {
    public static void main(String[] args) {
        Scanner ln=new Scanner(System.in);
        System.out.println("enter a,b and c values");
        int a= ln.nextInt();
        int b= ln.nextInt();
        int c= ln.nextInt();
        if(a>b && a>c)
        {
            System.out.println(a+" is largest");
        }
        else if(b>a && b>c)
        {
            System.out.println(b+" is largest");
        }
        else
        {
            System.out.println(c+" is largest");
        }


    }
}