public class SwitchStatements {
    public static void main(String[] args) {
        char c='R';
        switch (c)
        {
            case 'R':
                System.out.println("stop");
                break;
            case 'Y':
                System.out.println("be ready");
                break;
            case 'G':
                System.out.println("Go");
                break;
            default:
                System.out.println("wrong signals");
        }

    }
}