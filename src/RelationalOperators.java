import java.util.Scanner;

public class RelationalOperators{
    public static void main(String[] args) {
        Scanner rr=new Scanner(System.in);
        System.out.println("Enter the value of a and b");
        int a= rr.nextInt();
        int b=rr.nextInt();
        System.out.println("equalstoo"+" "+(a==b));
        System.out.println("not equalstoo"+" "+(a!=b));
        System.out.println("greaterthan"+" "+(a>b));
        System.out.println("lesserthan"+" "+(a<b));
        System.out.println("greaterthan or equalstoo"+" "+(a>=b));
        System.out.println("lessthan equalstoo"+" "+(a<=b));


    }
}