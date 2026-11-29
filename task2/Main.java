package task2;

public class Main {
    public static void main(String[] args) {
        Admin admin = new Admin();
        admin.username = "Admin1";
        admin.email = "admin@test.com";
        admin.displayUserInfo();
        admin.deleteUser("Giorgi");
        admin.deleteUser("");
    }
}
