package model.products;

public interface Rentable {
    boolean rent(Customer customer);
    boolean isAvailable();
    boolean returnProduct();
}
