package phonestore.model;

import java.math.BigDecimal;

public class Product {
    private int id;
    private String name;
    private String brand;
    private BigDecimal price;
    private int stock;

    public Product() {
    }

    public Product(String name, String brand, BigDecimal price, int stock) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Ten: %-25s | Hang: %-15s | Gia: %-12.2f | Ton: %-6d",
                id, name, brand, price, stock);
    }
}