import java.util.Scanner;

public class student {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter you name");
        String name=obj.nextLine();
        System.out.println("Enter you roll number");
        String rollnumber =obj.nextLine();
        System.out.println("Enter you branch");
        String branch=obj.nextLine();
        System.out.println("Enter you age");
        int age=obj.nextInt();
        System.out.println(name+" "+rollnumber+" "+branch+" "+age);


    }
}