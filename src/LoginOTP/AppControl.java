package LoginOTP;
import java.util.ArrayList;
import java.util.Random;

public class AppControl implements Authentication {
    private final ArrayList<User> users = new ArrayList<>();
    //Singleton
    private static final AppControl INSTANCE = new AppControl();
    private AppControl() {}

    public static AppControl getInstance() {
        return INSTANCE;
    }
    //Otp
    private String OTP;

    @Override
    public User login(String email, String password, String otp) {
        User currentUser = findUser(email);
        if (currentUser == null) {
            return null;
        }
        if (currentUser.getEmail().equalsIgnoreCase(email)
                && currentUser.getPassword().equals(password)
                && OTP != null
                && OTP.equals(otp)) {
            OTP = null;
            return currentUser;
        }
        return null;
    }

    @Override
    public boolean register(String username, String email, String password) {
        if (findUser(email) != null || findUser(username) != null) {
            return false;
        }
        users.add(new User(username, email, password));
        return true;
    }

    @Override
    public boolean logout() {
        OTP = "";
        return false;
    }

    @Override
    public String generateOTP() {
        OTP = "";
        Random random = new Random();
        StringBuilder otp = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            otp.append(random.nextInt(10));
        }
        OTP = otp.toString();
        return OTP;
    }

    @Override
    public boolean changeUsername(String username, String password, String newUsername) {
        User currentUser = findUser(username);
        if (currentUser == null) {
            return false;
        }
        if (currentUser.getPassword().equals(password)) {
            currentUser.setUsername(newUsername);
            return true;
        }
        return false;
    }

    @Override
    public boolean changePassword(String username, String password, String newUsername) {
        User currentUser = findUser(username);
        if (currentUser == null) {
            return false;
        }
        if (currentUser.getPassword().equals(password)) {
            currentUser.setPassword(newUsername);
            return true;
        }
        return false;
    }
    //Helper
    private User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)
                    || user.getEmail().equalsIgnoreCase(username)) {
                return user;
            }
        }
        return null;
    }
}
