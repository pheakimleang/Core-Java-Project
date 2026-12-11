package LoginOTP;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        AppControl control = AppControl.getInstance();
        Scanner scanner = new Scanner(System.in);
        int choice;
        boolean running = true;

        do {
            printForm();
            System.out.print("select your choice: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> {
                    int modifyChoice;
                    String email;
                    String password;
                    String otp;
                    User currentUserLogin;

                    while (true) {
                        System.out.print("enter email: ");
                        email = scanner.nextLine();
                        System.out.print("enter password: ");
                        password = scanner.nextLine();
                        otp = control.generateOTP();
                        System.out.println("[SMS] your OTP code: " + otp);
                        System.out.print("enter OTP: ");
                        otp = scanner.nextLine();
                        currentUserLogin = control.login(email, password, otp);

                        if (currentUserLogin != null) {
                            break;
                        }
                        System.out.println("invalid email, password or OTP");
                    }
                    System.out.println("-".repeat(30));
                    System.out.println("login success");
                    System.out.println("-".repeat(30));
                    boolean edit = true;

                    while (edit) {
                        printAction();
                        System.out.print("enter choice: ");
                        modifyChoice = Integer.parseInt(scanner.nextLine());
                        switch (modifyChoice) {
                            case 1 -> {
                                System.out.print("enter your new username: ");
                                String newUsername = scanner.nextLine();
                                control.changeUsername(currentUserLogin.getUsername(), password, newUsername);
                                System.out.println("-".repeat(30));
                                System.out.println("change username successfully");
                                System.out.println("-".repeat(30));
                            }
                            case 2 -> {
                                System.out.print("enter your new password: ");
                                String newPassword = scanner.nextLine();
                                control.changePassword(currentUserLogin.getUsername(), currentUserLogin.getPassword(), newPassword);
                                System.out.println("-".repeat(30));
                                System.out.println("change username successfully");
                                System.out.println("-".repeat(30));
                            }
                            case 3 -> {
                                System.out.println("-".repeat(30));
                                System.out.println(currentUserLogin);
                                System.out.println("-".repeat(30));
                            }
                            case 4 -> edit = false;
                        }
                    }
                }
                case 2 -> {
                    String username;
                    String email;
                    String password;

                    do {
                        System.out.print("enter username: ");
                        username = scanner.nextLine();
                        System.out.print("enter email: ");
                        email = scanner.nextLine();
                        System.out.print("enter password: ");
                        password = scanner.nextLine();
                    } while (!control.register(username, email, password));
                    System.out.println("-".repeat(30));
                    System.out.println("register success");
                    System.out.println("-".repeat(30));
                }
                case 3 -> {
                    System.out.println("-".repeat(30));
                    System.out.println("Exit application");
                    running = false;
                }
                default -> System.out.println("invalid try again");
            }
        } while (running);

        scanner.close();
    }

    public static void printForm() {
        String textBlock = """
                1.Login
                2.Register
                3.Exit
                """;
        System.out.print(textBlock);
    }

    public static void printAction() {
        String textBlock = """
                1.Change Username
                2.Change Password
                3.Show user
                4.Back
                """;
        System.out.print(textBlock);
    }
}
