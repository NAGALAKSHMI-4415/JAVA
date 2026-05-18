public class specialchar {
    public static void main(String[] args) {
        char c='g';
        if(c>='a' && c<='z')
        {
            System.out.println("Lowercase alphabet");
        }
        else if(c>='A' && c<='Z')
        {
            System.out.println("uppercase alphabet");
        }
        else if(c>='0'&& c<='9')
        {
            System.out.println("numbers");
        }
        else
        {
            System.out.println("special characters");
        }
    }
}