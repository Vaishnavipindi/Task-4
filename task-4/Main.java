import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Auth auth = new Auth();

        if(!auth.login())
            return;

        while(true) {
            System.out.println("1. Start Exam");
            System.out.println("2. Update Password");
            System.out.println("3. Logout");

            int ch = sc.nextInt();

            switch(ch) {
                case 1:
                    new Exam().startExam();
                    break;

                case 2:
                    auth.updateProfile();
                    break;

                case 3:
                    System.out.println("Logged Out!");
                    return;

                default:
                    System.out.println("Invalid");
            }
        }
    }
}
