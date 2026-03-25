package CLASE;

public class Credentials {
    private String email;
    private String email_password;

    public Credentials(String email , String email_password) {
        this.email_password = email_password;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }


    public String getEmail_password() {
        return email_password;
    }
}
