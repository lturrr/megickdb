package megickdb.shop.lab;

import megickdb.shop.dao.DataModificationDao;

import java.sql.SQLException;

public class Lab8Demo {

    public static void run() throws SQLException {

        DataModificationDao dao = new DataModificationDao();

        System.out.println(". UPDATE name товара #1:");
        boolean ok = dao.updateProductName(1, "Holly Wand (Exclusive Edition)");
        System.out.println(ok ? " Успешно" : "  Запись не найдена");

        System.out.println("\n. UPDATE price +10% (товар #4, RETURNING):");
        double newPrice = dao.increaseProductPrice(4, 10.0);
        if (newPrice > 0) System.out.printf(" Новая цена: %.2f%n", newPrice);
        else System.out.println(" Запись не найдена");

        System.out.println("\n. UPDATE price и stock (товар #2):");
        boolean ok2 = dao.updateProductPriceAndStock(2, 68.00, 10);
        System.out.println(ok2 ? " Успешно" : " Запись не найдена");

        System.out.println("\nМассовый UPDATE цен в категории Potions (+5%):");
        System.out.println("  До:");
        dao.getProductsByCategory("Potions").forEach(System.out::println);
        int cnt = dao.increasePricesByCategory("Potions", 5.0);
        System.out.printf(" Обновлено %d товаров%n", cnt);
        System.out.println("  После:");
        dao.getProductsByCategory("Potions").forEach(System.out::println);

        System.out.println("\nDELETE просроченных ингредиентов (RETURNING):");
        var deleted = dao.deleteExpiredIngredients();
        if (deleted.isEmpty()) System.out.println("Просроченных ингредиентов нет");
        else deleted.forEach(i -> System.out.println("  Удалён: " + i));

        System.out.println("\nПопытка удалить товар с продажами (ON DELETE RESTRICT):");
        System.out.println("  " + dao.tryDeleteProductWithRestrict(1));

    }

    private static void header(String title) {
        System.out.println("  " + title);
    }
}
