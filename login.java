
class LoginSecurity {

    // Instance variables
    String username;
    int loginAttempts;
    boolean isLocked;

    // Static variables
    static int maxAttempts = 3;

    // Static block
    static {

        System.out.println("Security Policy Loaded");
    }

    // Constructor
    LoginSecurity(String username) {

        this.username = username;
        loginAttempts = 0;
        isLocked = false;
    }

    // Instance method
    void login(boolean correctPassword) {

        if (isLocked) {

            System.out.println(username + " Account is Locked");
            return;
        }

        if (correctPassword) {

            System.out.println(username + " Login Successful");

            loginAttempts = 0;

        } else {

            loginAttempts++;

            System.out.println(username + " Incorrect Password");
            System.out.println("Attempts: " + loginAttempts);

            if (loginAttempts >= maxAttempts) {

                isLocked = true;

                System.out.println(username + " Account Locked");
            }
        }

        System.out.println();
    }

    // Static method
    static boolean canLogin(LoginSecurity user) {

        return !user.isLocked;
    }
}

public class login {

    public static void main(String[] args) {

        LoginSecurity u1 = new LoginSecurity("Arun");
        LoginSecurity u2 = new LoginSecurity("Priya");
        LoginSecurity u3 = new LoginSecurity("Kumar");

        // Successful login
        u1.login(true);

        // Incorrect password
        u2.login(false);
        u2.login(false);

        // Third incorrect attempt - account locked
        u2.login(false);

        // Another user login
        u3.login(false);

        // Checking login eligibility
        System.out.println("Arun Can Login: " +
                LoginSecurity.canLogin(u1));

        System.out.println("Priya Can Login: " +
                LoginSecurity.canLogin(u2));

        System.out.println("Kumar Can Login: " +
                LoginSecurity.canLogin(u3));
    }
}
