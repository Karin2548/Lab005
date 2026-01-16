import java.time.LocalDate;

public class Main
{
    public static void main(String[] args)
    {
        User john = new User();
        john.setName("john");
        john.setDob(LocalDate.of(1954, 1, 16));
        john.displayInfo();
        john.displayHappyBirthday();
        System.out.println("----------------------------------");

        Admin nicolas = new Admin("nicolas",1964,1,16);
        nicolas.displayInfo();
        nicolas.displayHappyBirthday();
        System.out.println("----------------------------------");
        nicolas.displayInfo(true);
        System.out.println("----------------------------------");
        nicolas.displayInfo(false);
    }
}