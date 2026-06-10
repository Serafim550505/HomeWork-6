//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Домашнее Задание № 6");
        System.out.println("Задача № 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println("i = " + i);
        }
        System.out.println();


        System.out.println("Задача № 2 ");
        for (int a = 10; a > 0; a--) {
            System.out.println("a = " + a);
        }
        System.out.println();


        System.out.println(" Задача № 3");
        for (int b = 0; b <= 17; b = b + 2) {
            System.out.println(" b = " + b);
        }
        System.out.println();


        System.out.println(" Задача № 4");
        for (int c = 10; c >= -10; c--) {
            System.out.println(" c = " + c);
        }
        System.out.println();


        System.out.println("Задача № 5 ");
        for (int y = 1904; y <= 2096; y = y + 4) {
            System.out.println(" год является високосным " + y);
        }
        System.out.println();


        System.out.println("Задача № 6 ");
        for (int d = 0; d <= 98; d = d + 7) {
            System.out.println(d);
        }
        System.out.println();


        System.out.println("Задача № 7");
        for (int e = 1; e <= 512; e = e * 2) {
            System.out.println(e);
        }
        System.out.println();


        System.out.println("Задача № 8");
        int savings = 0;
        int monthlyDeposit = 29000;

        for (int month = 1; month <= 12; month++) {
            savings += monthlyDeposit;

            System.out.println(
                    "Месяц " + month + ", сумма накоплений равна " + savings + " рублей");
        }
        System.out.println();


        System.out.println("Задача № 9 ");
        int total = 0;
        int deposit = 29000;

        for (int month = 1; month <= 12; month++) {
            total = total + total / 100;
            total = total + deposit;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + total + " рублей");
        }
        System.out.println();


        System.out.println("Задача 10");
        for (int i = 1; i <= 10; i++) {
            System.out.println("2 * " + i + " = " + (2 * i));
        }

    }
}









