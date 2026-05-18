public class Grademarks {
    public static void main(String[] args) {
        char c='A';
        switch (c)
        {
            case 'A':
                System.out.println("EXCELLENT");
                break;
            case 'B':
                System.out.println("VERY GOOD");
                break;
            case 'C':
                System.out.println("GOOD");
                break;
            case 'D':
                System.out.println("AVERAGE");
            default:
                System.out.println("NO GRADE");
        }

    }
}