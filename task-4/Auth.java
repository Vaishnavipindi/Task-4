import java.util.Scanner;

public class Auth {
    User1 user = new User1("vee", "1234");
    Scanner sc = new Scanner(System.in);

    public boolean login() {
        System.out.print("Username: ");
        String u = sc.next();
        System.out.print("Password: ");
        String p = sc.next();

        if(u.equals(user.username) && p.equals(user.password)) {
            System.out.println("Login Successful!\n");
            return true;
        }
        System.out.println("Invalid Credentials!\n");
        return false;
    }

    public void updateProfile() {
        System.out.print("Enter new password: ");
        user.password = sc.next();
        System.out.println("Password Updated!\n");
    }
}
