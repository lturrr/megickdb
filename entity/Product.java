package megickdb.shop.entity;

import java.math.BigDecimal;

public class Product {
    private Integer    id;
    private String     name;
    private String     category;
    private BigDecimal price;
    private Integer    stock;
    private Boolean    requiresLicense;

    public Product() {}

    public Product(String name, String category, BigDecimal price, int stock, boolean requiresLicense) {
        this.name            = name;
        this.category        = category;
        this.price           = price;
        this.stock           = stock;
        this.requiresLicense = requiresLicense;
    }

    public Integer    getId()                       { return id; }
    public void       setId(Integer id)             { this.id = id; }

    public String     getName()                     { return name; }
    public void       setName(String name)          { this.name = name; }

    public String     getCategory()                 { return category; }
    public void       setCategory(String category)  { this.category = category; }

    public BigDecimal getPrice()                    { return price; }
    public void       setPrice(BigDecimal price)    { this.price = price; }

    public Integer    getStock()                    { return stock; }
    public void       setStock(Integer stock)       { this.stock = stock; }

    public Boolean    getRequiresLicense()          { return requiresLicense; }
    public void       setRequiresLicense(Boolean r) { this.requiresLicense = r; }

    @Override
    public String toString() {
        return String.format("Product{id=%d, name='%s', category='%s', price=%.2f, stock=%d, licence=%s}",
                id, name, category, price, stock, requiresLicense);
    }
}
