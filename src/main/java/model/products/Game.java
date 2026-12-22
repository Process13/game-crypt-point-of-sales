package model.products;

public abstract class Game {
    private final String title;
    private final int price;
    private int stock;
    private final int productNumber;

    public Game(String title, int price, int productNumber, int stock) {
        this.title = title;
        this.price = price;
        this.productNumber = productNumber;
        this.stock = stock;
    }

    public String getTitle() {
        return title;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public int getProductNumber() {
        return productNumber;
    }
    public boolean reduceStock(int amount) {
        if (amount <=0 || amount > stock) {
            return false;
        }
        stock -= amount;
        return true;
    }
    public abstract String getDetails();
}
