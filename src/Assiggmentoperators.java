
import java.util.Scanner;

public class Assiggmentoperators {
    public static void main(String[] args) {
        Scanner ass=new Scanner(System.in);
        System.out.println("Enter the value of a");
        int a= ass.nextInt();
        System.out.println(a+=1);
        System.out.println(a-=1);
        System.out.println(a/=1);
        System.out.println(a%=1);
        System.out.println(a<=1);
        System.out.println(a>=1);
        System.out.println(a<<=1);
        System.out.println(a>>=1);
    }
}