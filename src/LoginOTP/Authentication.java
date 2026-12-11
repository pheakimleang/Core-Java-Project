package LoginOTP;

public interface Authentication {
    User login(String email, String password, String otp);
    boolean register(String username, String email, String password);
    boolean logout();
    String generateOTP();
    boolean changeUsername(String username, String Password, String newUsername);
    boolean changePassword(String username, String password, String newUsername);
}
