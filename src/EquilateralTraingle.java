import java.util.Scanner;

public class EquilateralTraingle{
    public static void main(String[] args) {
        Scanner et=new Scanner(System.in);
        System.out.println("Enter the value");
        int n= et.nextInt(); //n=4
        for(int i=1;i<=n;i++) // i=1;1<=4 -> true
        // i=2;2<=4 -> true
        // i=3;3<=4 -> true
        // i=4;4<=4 -> true
        // i=5;5<=4 -> false(break)
        {
            for(int k=1;k<=n-i;k++) // k=1;1<=4-1 = 1<=3 ->true                        // k=1;1<=4-3 = 1<=1 -> true
            // k=2;2<=4-1 = 2<=3 -> true                       // k=2;2<=4-3 = 2<=1 -> false(break)
            // k=3;3<=4-1 = 3<=3 - true                        // k=1;1<=4-4 = 1<=0 -> false(break)
            // k=4;4<=4-1 = 4<=3 -> false(break)
            // k=1;1<=4-2 = 1<=2 -> true
            // k=2;2<=4-2 = 2<=2 -> true
            // k=3;3<=4-2 = 3<=2 -> false(break)
            {
                System.out.print(" ");// _ _ _
                // _ _
                // _
            }

            for(int j=1;j<=i;j++) // j=1;1<=1 -> true             // j=1;1<=3 -> true                // j=2;2<=4 -> true
            // j=2;2<=1 -> false            // j=2;2<=3 -> true                // j=3;3<=4 -> true
            // j=1;1<=2 -> true             // j=3;3<=3 -> true                // j=4;4<=4 -> true
            // j=2;2<=2 -> true             // j=4;4<=3 -> false(break)        // j=5;5<=4 -> false(break)
            // j=3;3<=2 -> false            // j=1;1<=4 -> true
            {
                System.out.print("* "); //_ _ _ *
                // _ _ * *
                // _  * * *
                //   * * * *
            }
            System.out.println(" ");
        }
    }
}