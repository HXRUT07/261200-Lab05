//Piyarat Thammachaisu 680610769
import java.time.LocalDate;

public class Admin extends User{
    public Admin(String name, int year, int month, int date){
        super(name, year, month, date);
    }

    public Admin(){
        super();
    }

    @Override
    public String getInfo(){
        return super.getInfo() + " | User type: admin";
    }
    public String getInfo(boolean full){
        if (full){
            return this.getInfo() + " " + LocalDate.now();
        }
        else {
            return "Name: " + this.name;
        }
    }

    public int getAge() {
        return LocalDate.now().getYear() - this.dob.getYear();
    }

    @Override
    public String getBirthdayGreeting() {
        String msg = super.getBirthdayGreeting();
        if (isBirthday()) {
            return msg + " You are " + getAge() + " years old!";
        }
        return msg;
    }
}
