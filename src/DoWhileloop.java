import java.util.Scanner;

public class DoWhileloop {
    public static void main(String[] args) {
        Scanner dd = new Scanner(System.in);
        System.out.println("Enter the value");
        int n = dd.nextInt();
        int i = 0;
        do {
            System.out.println(i);
            i++;
        }
        while (i <= n);
    }
}