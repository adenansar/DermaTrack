package Models;

public class Admin extends Account {

    public Admin(String username, String password, String fullName) {
        super(username, password, fullName);
    }

    @Override
    public String getRoleDetails() {
        return "Administrator";
    }
}