package task2;
public class Admin extends User {
    public void deleteUser(String username) {
        if (username.length() > 0) {
            System.out.println("User deleted: " + username);
        } else {
            System.out.println("Invalid username");
        }
    }
}

