package mainpack;
import java.math.BigDecimal;
import java.util.Scanner;
public class Register {
    private Scanner scan;

    public Register(Scanner scan) {
        this.scan = scan;
    }
    private static final BigDecimal START_BALANCE = new BigDecimal("500");

    public User RegisterUser() {


        System.out.println("Создайте логин:");
        String login = scan.nextLine();
        System.out.println("Создайте пароль:");
        String password = scan.nextLine();

        return new User(login,password,START_BALANCE);
    }
}
