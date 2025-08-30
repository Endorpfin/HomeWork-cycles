//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){

        System.out.println("     Задача 1 ");
        //#1
        for (int i = 1; i <= 10; i ++){
            System.out.println( i );
        }

        System.out.println("     Задача 2 ");
        //#2
        for (int i = 10; i >= 1; i --){
            System.out.println( i );
        }

        System.out.println("     Задача 3 ");
        //#3
        for (int i = 0; i <= 17; i = i +2){
            System.out.println( i );
        }

        System.out.println("     Задача 4 ");
        //#4
        for (int i = 10; i >= -10; i --){
            System.out.println( i );
        }

        System.out.println("     Задача 5 ");
        //#5
        for (int i = 1904; i <= 2096; i = i + 4){
            System.out.println( i + " год является високосным");
        }

        System.out.println("     Задача 6 ");
        //#6
        for (int i = 7; i <= 98; i = i + 7){
            System.out.println( i );
        }

        System.out.println("     Задача 7 ");
        //#7
        for (int i = 1; i <= 512; i = i * 2){
            System.out.println( i );
        }

        System.out.println("     Задача 8 ");
        //#8
        int salary = 29000;
        int total = 0;
        for (int i = 1; i <= 12; i++) {
            total = total + salary;
            System.out.println("Месяц " + i + " Сумма накоплений = " + total);
        }

        System.out.println("     Задача 9 ");
        //#9
        int salary1 = 29000;
        int total1 = 0;
        for (int i = 1; i <= 12; i++) {
            total1 = total1 + total1/100;
            total1 = total1 + salary1;
            System.out.println("Месяц " + i + " Сумма накоплений = " + total1);
        }

        System.out.println("     Задача 10 ");
        //#10
        int number = 2;
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + "*" + i + "=" + number  * i);
        }


    }
}