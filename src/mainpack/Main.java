package mainpack;

import java.util.Scanner;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        InputHelper input = new InputHelper(scanner);
        MainMenu mainMenu = new MainMenu();
        Calc calc = new Calc(input,mainMenu);
        Register register = new Register(scanner);
        MinimalOrMaximal minimalOrMaximal = new MinimalOrMaximal(input,mainMenu);

        User user = register.RegisterUser();

        System.out.println("Введите логин:");
        String login = scanner.nextLine();

        System.out.println("Введите пароль:");
        String password = scanner.nextLine();

        if(!login.equals(user.getLogin()) || !user.checkPassword(password)) {
            System.out.println("! Неверные данные !");
            return;
        }

        boolean RunMenu = true;

        while(RunMenu) {

            mainMenu.Menu();

            Integer optionMenu = input.InputIntMenu("");

            if(optionMenu == null) {
                continue;
            }

            switch(optionMenu) {
                case 1:
                    System.out.printf("Ваш Баланс: %.02f $\n", user.getBalance());
                    break;

                case 2:
                    BigDecimal deposit = input.InputDecimal("Введите сумму:");
                    System.out.println(user.Deposit(deposit));
                    break;

                case 3:
                    BigDecimal winthraw = input.InputDecimal("Введите сумму:");
                    System.out.println(user.Winthraw(winthraw));
                    break;

                case 4:
                    calc.runCalc();
                    break;

                case 5:
                    minimalOrMaximal.runMinMax();
                    break;

                case 6:
                    System.out.println("До встречи " + login + "!");
                    RunMenu = false;
                    break;

                default:
                    System.out.println("! Неверная опция !");
                    break;



            }
        }
        scanner.close();




    }
}