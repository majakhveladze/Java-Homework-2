package task1;

public class Main {
    public static void main(String[] args) {
        User user1 = new User();
        user1.setUsername("Ana");
        user1.setPassword("Test1234");
        user1.setAge(25);

        user1.validateUser();
        User user2 = new User();

        user2.setUsername("Giorgi");
        user2.setPassword("1234");
        user2.setAge(25);

        user2.validateUser();
    }
}