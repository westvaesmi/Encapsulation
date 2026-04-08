package mainpack;
import java.util.Scanner;
public class Calc {

   private InputHelper input;
   private  MainMenu mainMenu;

    public Calc(InputHelper input,MainMenu mainMenu) {
        this.input = input;
        this.mainMenu = mainMenu;
    }


    private static final int MAX_BALANCE_CALC = 5_000_000;

    public void runCalc() {
        boolean numberCalc = true;

        while(numberCalc) {
            int num1 = input.InputIntFunction("Введите первое число:");
            int num2 = input.InputIntFunction("Введите второе число:");


            numberCalc = false;
            boolean runCalcMenu = true;


            while (runCalcMenu) {
                mainMenu.CalcMenu();

                Integer optionCalc = input.InputIntMenu("");

                if(optionCalc == null) {
                    continue;
                }

                switch (optionCalc) {
                    case 1:
                        long ResultAdd = (long) num1 + num2;

                        if(ResultAdd > MAX_BALANCE_CALC) {
                            System.out.println("! Превышен лимит в размере - 5.000.000 !");
                        } else if (ResultAdd < 0) {
                            System.out.println("! Упс... Это уже в минус. !");
                        } else {
                            System.out.println("result: " + ResultAdd);
                        }
                        break;

                    case 2:
                        long ResultSubtract = (long) num1 - num2;

                        if(ResultSubtract > MAX_BALANCE_CALC) {
                            System.out.println("! Превышен лимит в размере - 5.000.000 !");
                        } else if (ResultSubtract < 0) {
                            System.out.println("! Упс... Это уже в минус. !");
                        } else {
                            System.out.println("result: " + ResultSubtract);
                        }
                        break;

                    case 3:
                        long ResultMultiply = (long) num1 * num2;

                        if(ResultMultiply > MAX_BALANCE_CALC) {
                            System.out.println("! Превышен лимит в размере - 5.000.000 !");
                        } else if (ResultMultiply < 0) {
                            System.out.println("! Упс... Это уже в минус. !");
                        } else {
                            System.out.println("result: " + ResultMultiply);
                        }
                        break;

                    case 4:

                        if(num2 == 0) {
                            System.out.println("! На 0 делить нельзя !");
                        } else {
                            System.out.println("result: " + ((double) num1 / num2));
                        }
                        break;

                    case 5:
                        runCalcMenu = false;
                        numberCalc = true;
                        break;

                    case 6:
                        runCalcMenu = false;
                        break;

                    default:
                        System.out.println("! Неверная опция !");
                        break;

                }
            }

        }
    }

}
