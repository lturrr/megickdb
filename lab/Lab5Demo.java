package megickdb.shop.lab;

import megickdb.shop.Connection;

import java.sql.SQLException;

public class Lab5Demo {

    public static void run() throws SQLException {

        try (var conn = Connection.getConnection();
             var rs = conn.getMetaData().getColumns(null, "magic_shop", "product", null)) {
            System.out.printf("  %-20s %-15s%n", "Столбец", "Тип");
            System.out.println("  " + "-".repeat(38));
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("  %-20s %s(%d)%n",
                        rs.getString("COLUMN_NAME"),
                        rs.getString("TYPE_NAME"),
                        rs.getInt("COLUMN_SIZE"));
            }
            if (!found) System.out.println("  (таблица не найдена в схеме)");
        }
    }

    private static void header(String title) {
        System.out.println("\n" + "═".repeat(65));
        System.out.println("  " + title);
        System.out.println("═".repeat(65) + "\n");
    }
}
