package mainpack;

import java.util.Scanner;

public class MinimalOrMaximal {

    private static final int ARRAY_LENGTH = 4;

    private InputHelper input;
    private MainMenu mainMenu;

    public MinimalOrMaximal(InputHelper input,MainMenu mainMenu) {
        this.input = input;
        this.mainMenu = mainMenu;
    }


    public void runMinMax() {
        boolean run = true;



        while (run) {
            mainMenu.showMinMaxMenu();
            Integer choice = input.InputIntMenu("");

            if (choice == null) {
                continue;
            }

            if (choice == 3) {
                break;
            }

            int[] numbers = new int[ARRAY_LENGTH];
            for (int i = 0; i < ARRAY_LENGTH; i++) {
                numbers[i] = input.InputIntFunction("Введите число " + (i + 1) + ": ");
            }

            if (choice == 1) {
                System.out.println("Минимальное число: " + findMinOrMax(numbers, true));
            } else if (choice == 2) {
                System.out.println("Максимальное число: " + findMinOrMax(numbers, false));
            } else {
                System.out.println("Неверная опция!");
            }
        }
    }

    private int findMinOrMax(int[] numbers, boolean findMin) {
        int result = numbers[0];
        for (int n : numbers) {
            if (findMin && n < result) result = n;
            if (!findMin && n > result) result = n;
        }
        return result;
    }
}
