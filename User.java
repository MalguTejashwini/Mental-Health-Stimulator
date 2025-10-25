import java.util.Scanner;

public class User implements UserInterface {
    private String username;

    
    public void login() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter your username to login: ");
        username = sc.nextLine().trim();
        while (username.isEmpty()) {
            System.out.print("Username cannot be empty. Please enter your username: ");
            username = sc.nextLine().trim();
        }
    }

    public String getUsername() {
        return username;
    }
}
