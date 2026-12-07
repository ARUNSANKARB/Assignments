package login.main;
import login.repository.UserRepository;
import login.service.AuthService;

import java.util.Scanner;

public class LoginApp {
void main(){
    Scanner sc = new Scanner(System.in);
    AuthService authService = new AuthService();
    while (true){
        IO.println("press 1.Login");
        IO.println("press 2.Signup");
        IO.println("press 3.Reset password");
        IO.println("press 0.Exit");
        int input = sc.nextInt();
        if(input==0){
            IO.println("Exiting....");
            break;
        }
        switch (input){
            case 1 -> {
                IO.println("Enter username");
                String username = sc.next();
                IO.println("Enter password");
                String password = sc.next();
                boolean isValid = authService.processLogin("bas","harry@123");
                if(isValid){
                    IO.println("Welcome" + username);
                    break;
                }
                else {
                    IO.println("Inavalid ");
                    break;
                }

            }

        }
    }
}
}
