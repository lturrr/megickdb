package megickdb.shop.lab;

import megickdb.shop.dao.AnalyticsDaoWithJoins;

import java.sql.SQLException;

public class Lab9Demo {

    public static void run() throws SQLException {

        AnalyticsDaoWithJoins dao = new AnalyticsDaoWithJoins();

        System.out.println("INNER JOIN — покупатели + их лицензии:");
        var rows = dao.getCustomersWithLicense();
        if (rows.isEmpty()) System.out.println("  (нет данных)");
        else rows.forEach(System.out::println);

        System.out.println("\nINNER JOIN 3 таблицы — зелья + рецепт + ингредиенты:");
        rows = dao.getPotionsWithIngredients();
        if (rows.isEmpty()) System.out.println("  (нет данных)");
        else rows.forEach(System.out::println);

        System.out.println("\nLEFT JOIN — товары, которые ни разу не продавали:");
        rows = dao.getProductsNeverSold();
        if (rows.isEmpty()) System.out.println("Все товары хотя бы раз продавались");
        else rows.forEach(r -> System.out.println("  Ни разу не продан: " + r));

        System.out.println("\nLEFT JOIN — покупатели без ни одной продажи:");
        rows = dao.getCustomersWithoutSales();
        if (rows.isEmpty()) System.out.println(" У всех покупателей есть продажи");
        else rows.forEach(r -> System.out.println("  Нет продаж: " + r));

        System.out.println("\nТовары дороже среднего (подзапрос в WHERE):");
        rows = dao.getProductsAboveAveragePrice();
        if (rows.isEmpty()) System.out.println("  (нет данных)");
        else rows.forEach(System.out::println);

        System.out.println("\nПокупатели факультета Gryffindor (IN + подзапрос):");
        rows = dao.getCustomersByFaculty("Gryffindor");
        if (rows.isEmpty()) System.out.println("  (нет данных)");
        else rows.forEach(System.out::println);

        System.out.println("\nПокупатели с хотя бы одной продажей (EXISTS):");
        rows = dao.getCustomersWithSales();
        if (rows.isEmpty()) System.out.println("  (нет данных)");
        else rows.forEach(System.out::println);

        System.out.println("\nТовары + количество продаж (скалярный подзапрос):");
        rows = dao.getProductsWithSaleCount();
        if (rows.isEmpty()) System.out.println("  (нет данных)");
        else rows.forEach(System.out::println);

        System.out.println("\nодажи лицензионных товаров (комплексный JOIN):");
        rows = dao.getLicensedProductSales();
        if (rows.isEmpty()) System.out.println("  (нет данных)");
        else rows.forEach(System.out::println);
    }

    private static void header(String title) {
        System.out.println("  " + title);
    }
}
