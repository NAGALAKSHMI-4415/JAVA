import java.util.Scanner;

public class AithmaticOperators {
    public static void main(String[] args) {
        Scanner ar= new Scanner(System.in);
        System.out.println("Enter a and b values");
        int a=ar.nextInt();
        int b= ar.nextInt();
        System.out.println("Addition"+" "+(a+b));
        System.out.println("Multiplication"+" "+(a*b));
        System.out.println("Division"+" "+(a/b));
        System.out.println("Subtraction"+" "+(a-b));
        System.out.println("modulus"+" "+(a%b));

    }
}
