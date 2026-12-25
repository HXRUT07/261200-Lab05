//Piyarat Thammachaisu 680610769
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        User john = new User("John",1954, 2 ,18);
        System.out.println(john.getInfo());
        Admin nicolas = new Admin("Nicolas", 1964, 1, 7);
        System.out.println(nicolas.getInfo());
        System.out.println(nicolas.getInfo(true));
        System.out.println(nicolas.getInfo(false));

        // Lab 5.2: birthday = today's month/day in a past year
        LocalDate today = LocalDate.now();
        User alice = new User("Alice", 2000, today.getMonthValue(), today.getDayOfMonth());
        Admin admin = new Admin("Nicolas", 1964, today.getMonthValue(), today.getDayOfMonth());
        System.out.println(alice.getBirthdayGreeting());
        System.out.println(admin.getBirthdayGreeting());
        System.out.println(john.getBirthdayGreeting());
    }
}
