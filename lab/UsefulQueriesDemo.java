package megickdb.shop.lab;

import megickdb.shop.Connection;

import java.sql.SQLException;

public class UsefulQueriesDemo {

    public static void run() throws SQLException {


        header("Все товары");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT name, category, price, stock FROM product ORDER BY category, name")) {
            System.out.printf("  %-28s  %-14s  %-8s  %s%n", "Название", "Категория", "Цена", "Остаток");
            System.out.println("  " + "-".repeat(62));
            int cnt = 0;
            while (rs.next()) {
                System.out.printf("  %-28s  %-14s  %-8.2f  %d%n",
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock"));
                cnt++;
            }
            if (cnt == 0) System.out.println("  (нет данных)");
        }

        header("Список покупателей");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT full_name, faculty, license_number FROM customer ORDER BY full_name")) {
            System.out.printf("  %-25s  %-14s  %s%n", "Имя", "Факультет", "Лицензия");
            System.out.println("  " + "-".repeat(58));
            int cnt = 0;
            while (rs.next()) {
                String lic = rs.getString("license_number");
                System.out.printf("  %-25s  %-14s  %s%n",
                        rs.getString("full_name"),
                        rs.getString("faculty") != null ? rs.getString("faculty") : "-",
                        lic != null ? lic : "нет");
                cnt++;
            }
            if (cnt == 0) System.out.println("  (нет данных)");
        }

        header("Лицензионные товары");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT name, category, price, stock FROM product " +
                             "WHERE requires_license = TRUE ORDER BY name")) {
            System.out.printf("  %-28s  %-14s  %-8s  %s%n", "Название", "Категория", "Цена", "Остаток");
            System.out.println("  " + "-".repeat(62));
            int cnt = 0;
            while (rs.next()) {
                System.out.printf("  %-28s  %-14s  %-8.2f  %d%n",
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock"));
                cnt++;
            }
            if (cnt == 0) System.out.println("  (нет данных)");
        }

        header("Количество товаров по категориям");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT category, COUNT(*) AS total_products, SUM(stock) AS total_stock " +
                             "FROM product GROUP BY category ORDER BY total_products DESC")) {
            System.out.printf("  %-16s  %-9s  %s%n", "Категория", "Товаров", "Всего на складе");
            System.out.println("  " + "-".repeat(42));
            int cnt = 0;
            while (rs.next()) {
                System.out.printf("  %-16s  %-9d  %d%n",
                        rs.getString("category"),
                        rs.getInt("total_products"),
                        rs.getInt("total_stock"));
                cnt++;
            }
            if (cnt == 0) System.out.println("  (нет данных)");
        }


        header("Товары без продаж");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery("""
                     SELECT p.name, p.category, p.price
                     FROM product p
                     LEFT JOIN sale_item si ON si.product_id = p.id
                     WHERE si.sale_id IS NULL
                     ORDER BY p.name
                     """)) {
            System.out.printf("  %-28s  %-14s  %s%n", "Название", "Категория", "Цена");
            System.out.println("  " + "-".repeat(55));
            int cnt = 0;
            while (rs.next()) {
                System.out.printf("  %-28s  %-14s  %.2f%n",
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price"));
                cnt++;
            }
            if (cnt == 0) System.out.println("  Все товары хотя бы раз продавались");
        }
    }

    private static void header(String title) {
        System.out.println("\n" + title);
    }
}