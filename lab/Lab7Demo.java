package megickdb.shop.lab;

import megickdb.shop.Connection;
import megickdb.shop.dao.CustomerDao;
import megickdb.shop.dao.ProductDao;
import megickdb.shop.entity.Customer;

import java.sql.SQLException;

public class Lab7Demo {

    public static void run() throws SQLException {

        CustomerDao custDao    = new CustomerDao();
        ProductDao  productDao = new ProductDao();

        System.out.println("SERT в customer (RETURNING id):");
        var testCustomer = new Customer("Test Wizard", "Hufflepuff");
        testCustomer.setWizardParams("{\"level\":1,\"spec\":\"test\"}");
        custDao.insert(testCustomer);
        System.out.println("Вставлен: " + testCustomer);

        System.out.println("\nВсе товары (SELECT *):");
        productDao.findAll().forEach(p -> System.out.println("  " + p));

        System.out.println("\nПроекция — name, category, price:");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT name, category, price FROM product ORDER BY category, name")) {
            while (rs.next())
                System.out.printf("  %-28s  %-14s  %.2f%n",
                        rs.getString("name"), rs.getString("category"), rs.getDouble("price"));
        }

        System.out.println("\nТовары с ценой > 100:");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT name, price FROM product WHERE price > 100 ORDER BY price DESC")) {
            int cnt = 0;
            while (rs.next()) {
                System.out.printf("  %-28s  %.2f%n", rs.getString("name"), rs.getDouble("price"));
                cnt++;
            }
            if (cnt == 0) System.out.println("  (нет записей)");
        }

        System.out.println("\nWHERE name = 'Felix Felicis':");
        try (var conn = Connection.getConnection();
             var ps = conn.prepareStatement("SELECT id, name, price FROM product WHERE name = ?")) {
            ps.setString(1, "Felix Felicis");
            try (var rs = ps.executeQuery()) {
                if (rs.next())
                    System.out.printf("  id=%d  %s  %.2f%n",
                            rs.getInt("id"), rs.getString("name"), rs.getDouble("price"));
                else
                    System.out.println(" Не найдено");
            }
        }

        System.out.println("\nPotions дороже 100 (AND):");
        try (var conn = Connection.getConnection();
             var ps = conn.prepareStatement(
                     "SELECT name, price FROM product WHERE category = ? AND price > 100 ORDER BY price")) {
            ps.setString(1, "Potions");
            try (var rs = ps.executeQuery()) {
                int cnt = 0;
                while (rs.next()) {
                    System.out.printf("  %-28s  %.2f%n", rs.getString("name"), rs.getDouble("price"));
                    cnt++;
                }
                if (cnt == 0) System.out.println("  (нет записей)");
            }
        }

        System.out.println("\nWands или Broomsticks (IN):");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT name, category, price FROM product " +
                     "WHERE category IN ('Wands','Broomsticks') ORDER BY category, name")) {
            int cnt = 0;
            while (rs.next()) {
                System.out.printf("  %-28s  %-14s  %.2f%n",
                        rs.getString("name"), rs.getString("category"), rs.getDouble("price"));
                cnt++;
            }
            if (cnt == 0) System.out.println("  (нет записей)");
        }

        System.out.println("\nПокупатели без лицензии (IS NULL):");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT full_name, faculty FROM customer WHERE license_number IS NULL ORDER BY full_name")) {
            int cnt = 0;
            while (rs.next()) {
                System.out.printf("  %-22s  %s%n", rs.getString("full_name"), rs.getString("faculty"));
                cnt++;
            }
            if (cnt == 0) System.out.println("  (нет записей)");
        }

        System.out.println("\nТоп-3 самых дорогих товара:");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT name, price FROM product ORDER BY price DESC LIMIT 3")) {
            while (rs.next())
                System.out.printf("  %-28s  %.2f%n", rs.getString("name"), rs.getDouble("price"));
        }

        System.out.println("\nЦена с налогом 20%:");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT name, price, ROUND(price * 1.20, 2) AS price_with_tax " +
                     "FROM product ORDER BY price DESC LIMIT 5")) {
            System.out.printf("  %-28s  %-10s  %s%n", "Товар", "Цена", "С налогом");
            while (rs.next())
                System.out.printf("  %-28s  %-10.2f  %.2f%n",
                        rs.getString("name"), rs.getDouble("price"), rs.getDouble("price_with_tax"));
        }

        System.out.println("\nИмя + факультет (CONCAT_WS):");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT CONCAT_WS(' | ', full_name, faculty) AS customer_info " +
                     "FROM customer ORDER BY full_name")) {
            while (rs.next()) System.out.println("  " + rs.getString("customer_info"));
        }

        custDao.delete(testCustomer.getId());
        System.out.println("\n  (тестовый покупатель удалён)");
    }

    private static void header(String title) {
        System.out.println("\n" + "═".repeat(65));
        System.out.println("  " + title);
        System.out.println("═".repeat(65) + "\n");
    }
}
