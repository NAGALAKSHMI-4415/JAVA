import java.util.Scanner;

public class leapyear {
    public static void main(String[] args) {
        Scanner ly=new Scanner(System.in);
        System.out.println("enter the year");
        int year= ly.nextInt();
        if(year%4==0 && year%100!=0 || year%400==0)
        {
            System.out.println(year+" leap year");
        }
        else
        {
            System.out.println(year+" not leap year");
        }

    }
}