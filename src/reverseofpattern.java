import java.util.Scanner;

public class reverseofpattern {
    public static void main(String[] args) {
        Scanner rp=new Scanner(System.in);
        System.out.println("Enter the value");
        int n= rp.nextInt(); //n=4
        for(int i=n;i>=1;i--) //int i=4;4>=1 -> true
        //int i=3;3>=1 -> true
        //int i=2;2>=1 -> true
        //int i=1;1>=1 -> true
        {
            for(int j=1;j<=i;j++) // j=1;1<=4 -> true                                  //j=1;1<=2 -> true
            // j=2;2<=4 -> true                                  // j=2;2<=2 -> true
            // j=3;3<=4 -> true                                  // j=3;3<=2 -> false(break)
            // j=4;4<=4 -> true                                  // j=1;1<=1 -> true
            // j=5;5<=4 -> false(break the inside loop)          // j=2;2<=1 -> false(break)
            // j=1;1<=3 -> true
            // j=2;2<=3 -> true
            // j=3;3<=3 -> true
            // j=4;4<=3 -> false(break the inside loop)
            {
                System.out.print(j+ " "); // * * * *
                // * * *
                // * *
                // *
            }
            System.out.println();
        }
    }
}