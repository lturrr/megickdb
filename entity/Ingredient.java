package megickdb.shop.entity;

import java.time.LocalDate;

public class Ingredient {
    private Integer   id;
    private String    name;
    private String    unit;
    private Integer   stock;
    private LocalDate expiryDate;

    public Integer   getId()                        { return id; }
    public void      setId(Integer id)              { this.id = id; }

    public String    getName()                      { return name; }
    public void      setName(String name)           { this.name = name; }

    public String    getUnit()                      { return unit; }
    public void      setUnit(String unit)           { this.unit = unit; }

    public Integer   getStock()                     { return stock; }
    public void      setStock(Integer stock)        { this.stock = stock; }

    public LocalDate getExpiryDate()                { return expiryDate; }
    public void      setExpiryDate(LocalDate d)     { this.expiryDate = d; }

    @Override
    public String toString() {
        return String.format("Ingredient{id=%d, name='%s', stock=%d, expiry=%s}",
                id, name, stock, expiryDate);
    }
}
