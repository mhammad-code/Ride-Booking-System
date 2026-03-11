package rideshare;

public class User {
    protected String name;
    protected String email;
    protected String password;

    public User(String name, String email, String password){
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getEmail() { return email; }
    public String getName() { return name; }

    public boolean login(String email, String password){
        return this.email.equals(email) && this.password.equals(password);
    }
}
