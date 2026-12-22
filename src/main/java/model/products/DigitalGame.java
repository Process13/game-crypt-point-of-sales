package model.products;

public class DigitalGame extends Game implements Buyable {
    private final Platform platform;

    public DigitalGame(String title, int price, int productNumber, int stock, Platform platform) {
        super(title, price, productNumber, stock);
        this.platform = platform;
    }

    @Override
    public String getDetails() {
        return getTitle() + " (" + platform.getDisplayName() + ")";
    }
    @Override
    public boolean buy() {
        return reduceStock(1);
    }
}
