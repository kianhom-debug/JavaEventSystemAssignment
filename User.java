public class User {
    private int userId;
    private String name;
    private String email;
    private String password;

    public User(int userId, String name, String email, String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public boolean login(String inputPassword) {
        if (inputPassword.equals(password)) {
            System.out.println(name + " logged in successfully!");
            return true;
        } else {
            System.out.println("Incorrect password!");
            return false;
        }
    }

    public void logout() {
        System.out.println(name + " logged out.");
    }

    public void displayProfile() {
        System.out.println("User ID: " + userId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}
