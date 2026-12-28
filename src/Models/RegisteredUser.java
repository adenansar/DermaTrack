package Models;

public class RegisteredUser extends Account {

    public RegisteredUser(String username, String password, String fullName) {
        super(username, password, fullName);
    }

    @Override
    public String getRoleDetails() {
        return "Registered User";
    }
}