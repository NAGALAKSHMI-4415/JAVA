import java.util.Scanner;

public class LogicalOperators {
    public static void main(String[] args) {
        Scanner lg=new Scanner(System.in);
        System.out.println("Enter the value of a and b");
        int a=lg.nextInt();
        int b=lg.nextInt();
        System.out.println(a>b && b==0);
        System.out.println(a!=b || b<2);
        System.out.println(!(a>b && b==0));


    }
}
