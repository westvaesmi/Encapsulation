package mainpack;

import java.util.Scanner;
import java.math.BigDecimal;

public class InputHelper {

    private Scanner scans;

    public InputHelper(Scanner scans) {
        this.scans = scans;
    }

    public Integer InputIntMenu(String prompt) {

        while(true) {

            if(!prompt.isEmpty()) {
                System.out.println(prompt);
            }

            try {
                return Integer.parseInt(scans.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("! Ошибка ввода !");
                return null;
            }
        }
    }

    public Integer InputIntFunction(String prompt) {
        while(true) {

            if(!prompt.isEmpty()) {
                System.out.println(prompt);
            }

            try {
                return Integer.parseInt(scans.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("! Ошибка ввода !");
            }
        }
    }


    public BigDecimal InputDecimal(String prompt) {
        while(true) {

            if(!prompt.isEmpty()) {
                System.out.println(prompt);
            }

            try {
                return new BigDecimal(scans.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("! Ошибка ввода !");
            }
        }
    }
}