package megickdb.shop;

import megickdb.shop.lab.*;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            System.out.print("Введите номер: ");
            String input = scanner.nextLine().trim();

            try {
                switch (input) {
                    case "5"  -> Lab5Demo.run();
                    case "6"  -> Lab6Demo.run();
                    case "7"  -> Lab7Demo.run();
                    case "8"  -> Lab8Demo.run();
                    case "9"  -> Lab9Demo.run();
                    case "10" -> UsefulQueriesDemo.run();
                    case "0"  -> { System.out.println("До свидания!"); return; }
                    default   -> System.out.println(" Неверный выбор. Введите 0–10.");
                }
            } catch (SQLException e) {
                System.err.println(" Ошибка БД: " + e.getMessage());
                e.printStackTrace();
            }

            System.out.print("\nНажмите Enter для возврата в меню...");
            scanner.nextLine();
        }
    }

    private static void printMenu() {

        System.out.println("5:  Физическое проектирование ");
        System.out.println("6: DDL (CREATE / ALTER / DROP TABLE)");
        System.out.println("7:  DML — INSERT и базовые SELECT");
        System.out.println("8:  UPDATE, DELETE, TRUNCATE");
        System.out.println("9:  JOIN и подзапросы");
        System.out.println("10: 5 полезных SQL-запросов к базе");
        System.out.println("0: Выход");
    }
}
