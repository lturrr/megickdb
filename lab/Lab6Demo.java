package megickdb.shop.lab;

import megickdb.shop.Connection;

import java.sql.SQLException;

public class Lab6Demo {

    public static void run() throws SQLException {

        String[] createStatements = {
            """
            CREATE TABLE IF NOT EXISTS magic_shop.license (
                license_number VARCHAR(50) CONSTRAINT pk_license PRIMARY KEY,
                license_type   VARCHAR(50) NOT NULL,
                issued_date    DATE NOT NULL,
                expiry_date    DATE NOT NULL CONSTRAINT chk_license_dates CHECK (expiry_date > issued_date),
                issued_by      VARCHAR(100)
            )""",
            """
            CREATE TABLE IF NOT EXISTS magic_shop.ingredient (
                id          INT GENERATED ALWAYS AS IDENTITY CONSTRAINT pk_ingredient PRIMARY KEY,
                name        VARCHAR(100) NOT NULL CONSTRAINT uq_ingredient_name UNIQUE,
                unit        VARCHAR(20)  NOT NULL,
                stock       INT NOT NULL DEFAULT 0 CONSTRAINT chk_ingredient_stock CHECK (stock >= 0),
                expiry_date DATE
            )""",
            """
            CREATE TABLE IF NOT EXISTS magic_shop.product (
                id               INT GENERATED ALWAYS AS IDENTITY CONSTRAINT pk_product PRIMARY KEY,
                name             VARCHAR(100)  NOT NULL CONSTRAINT uq_product_name UNIQUE,
                category         VARCHAR(50)   NOT NULL,
                price            NUMERIC(10,2) NOT NULL CONSTRAINT chk_product_price CHECK (price >= 0),
                stock            INT           NOT NULL DEFAULT 0 CONSTRAINT chk_product_stock CHECK (stock >= 0),
                requires_license BOOLEAN       NOT NULL DEFAULT FALSE
            )""",
            """
            CREATE TABLE IF NOT EXISTS magic_shop.customer (
                id             INT GENERATED ALWAYS AS IDENTITY CONSTRAINT pk_customer PRIMARY KEY,
                full_name      VARCHAR(100) NOT NULL,
                birth_date     DATE,
                faculty        VARCHAR(50),
                wizard_params  JSONB,
                license_number VARCHAR(50) CONSTRAINT fk_customer_license
                                   REFERENCES magic_shop.license(license_number) ON DELETE SET NULL
            )""",
            """
            CREATE TABLE IF NOT EXISTS magic_shop.wand (
                id            INT GENERATED ALWAYS AS IDENTITY CONSTRAINT pk_wand PRIMARY KEY,
                product_id    INT NOT NULL CONSTRAINT uq_wand_product UNIQUE
                                  CONSTRAINT fk_wand_product REFERENCES magic_shop.product(id) ON DELETE CASCADE,
                wood_type     VARCHAR(50),
                core_type     VARCHAR(50),
                length_inches INT CONSTRAINT chk_wand_length CHECK (length_inches > 0),
                flexibility   VARCHAR(50)
            )""",
            """
            CREATE TABLE IF NOT EXISTS magic_shop.potion (
                id              INT GENERATED ALWAYS AS IDENTITY CONSTRAINT pk_potion PRIMARY KEY,
                product_id      INT NOT NULL CONSTRAINT uq_potion_product UNIQUE
                                    CONSTRAINT fk_potion_product REFERENCES magic_shop.product(id) ON DELETE CASCADE,
                name            VARCHAR(100) NOT NULL,
                effect          TEXT,
                brew_difficulty INT CONSTRAINT chk_potion_difficulty CHECK (brew_difficulty BETWEEN 1 AND 10),
                brew_minutes    INT CONSTRAINT chk_potion_minutes CHECK (brew_minutes > 0)
            )""",
            """
            CREATE TABLE IF NOT EXISTS magic_shop.sale (
                id             INT GENERATED ALWAYS AS IDENTITY CONSTRAINT pk_sale PRIMARY KEY,
                customer_id    INT NOT NULL CONSTRAINT fk_sale_customer
                                   REFERENCES magic_shop.customer(id) ON DELETE RESTRICT,
                sold_at        TIMESTAMP NOT NULL DEFAULT NOW(),
                license_number VARCHAR(50) CONSTRAINT fk_sale_license
                                   REFERENCES magic_shop.license(license_number) ON DELETE SET NULL
            )""",
            """
            CREATE TABLE IF NOT EXISTS magic_shop.sale_item (
                sale_id       INT NOT NULL CONSTRAINT fk_sale_item_sale
                                  REFERENCES magic_shop.sale(id) ON DELETE CASCADE,
                product_id    INT NOT NULL CONSTRAINT fk_sale_item_product
                                  REFERENCES magic_shop.product(id) ON DELETE RESTRICT,
                quantity      INT NOT NULL DEFAULT 1 CONSTRAINT chk_sale_item_qty CHECK (quantity > 0),
                price_at_sale NUMERIC(10,2) NOT NULL CONSTRAINT chk_sale_item_price CHECK (price_at_sale >= 0),
                CONSTRAINT pk_sale_item PRIMARY KEY (sale_id, product_id)
            )""",
            """
            CREATE TABLE IF NOT EXISTS magic_shop.recipe (
                potion_id     INT NOT NULL CONSTRAINT fk_recipe_potion
                                  REFERENCES magic_shop.potion(id) ON DELETE CASCADE,
                ingredient_id INT NOT NULL CONSTRAINT fk_recipe_ingredient
                                  REFERENCES magic_shop.ingredient(id) ON DELETE RESTRICT,
                quantity      NUMERIC(8,2) NOT NULL CONSTRAINT chk_recipe_qty CHECK (quantity > 0),
                unit          VARCHAR(20) NOT NULL,
                CONSTRAINT pk_recipe PRIMARY KEY (potion_id, ingredient_id)
            )"""
        };

        try (var conn = Connection.getConnection();
             var stmt = conn.createStatement()) {
            for (String sql : createStatements) {
                stmt.executeUpdate(sql);
            }
        }
        System.out.println("Успешно — все таблицы созданы (или уже существуют)");

        System.out.println("\nALTER TABLE — три операции над product:");
        try (var conn = Connection.getConnection();
             var stmt = conn.createStatement()) {
            stmt.executeUpdate("ALTER TABLE magic_shop.product ADD COLUMN IF NOT EXISTS discount_percent NUMERIC(5,2)");
            try {
                stmt.executeUpdate("ALTER TABLE magic_shop.product ADD CONSTRAINT chk_product_discount CHECK (discount_percent BETWEEN 0 AND 100)");
            } catch (SQLException e) {
                System.out.println("  ~ Ограничение уже существует, пропущено");
            }
            stmt.executeUpdate("ALTER TABLE magic_shop.product DROP COLUMN IF EXISTS discount_percent");
        }

        System.out.println("\nТаблицы схемы magic_shop в БД:");
        try (var conn = Connection.getConnection();
             var rs = conn.createStatement().executeQuery(
                     "SELECT table_name FROM information_schema.tables " +
                     "WHERE table_schema = 'magic_shop' ORDER BY table_name")) {
            while (rs.next()) System.out.println("  • " + rs.getString("table_name"));
        }
    }

    private static void header(String title) {
        System.out.println("\n" + "═".repeat(65));
        System.out.println("  " + title);
        System.out.println("═".repeat(65) + "\n");
    }
}
