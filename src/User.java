//Piyarat Thammachaisu 680610769
import java.time.LocalDate;

public class User {
    protected String name;
    protected LocalDate dob;

    public String getName() {
        return name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDob(LocalDate dob) {
        if (dob != null && !dob.isAfter(LocalDate.now())) {
            this.dob = dob;
        } else {
            this.dob = LocalDate.now();
        }
    }

    public void setDob(int year, int month, int date) {
        setDob(LocalDate.of(year, month, date));
    }

    public User() {
        this.setName("Unknown");
        this.dob = LocalDate.now();
    }

    public User(String name, int year, int month, int date) {
        this.setName(name);
        this.setDob(year, month, date);
    }

    public String getInfo() {
        return "Name: " + this.name + ", DOB: " + this.dob;
    }

    public boolean isBirthday() {
        LocalDate today = LocalDate.now();
        return this.dob.getMonthValue() == today.getMonthValue()
                && this.dob.getDayOfMonth() == today.getDayOfMonth();
    }

    public String getBirthdayGreeting() {
        if (isBirthday()) {
            return "Happy birthday " + this.name + "!";
        }
        return "It is not " + this.name + "'s birthday today.";
    }
}