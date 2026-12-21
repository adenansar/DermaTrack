
package models;

import java.io.Serializable;

public abstract class Account implements Serializable {

    private String username;
    private String password;
    private String fullName;

    public Account(String username, String password, String fullName) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    // Child classes must provide their own role information.
    public abstract String getRoleDetails();
}
