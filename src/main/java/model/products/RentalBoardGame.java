package model.products;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class RentalBoardGame implements Rentable{
    private static final int STANDARD_RENTAL_DAYS = 30;
    private static final DateTimeFormatter RETURN_DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final BoardGame boardGame;
    private final int rentalPrice;
    private Customer rentedBy;
    private LocalDateTime rentedOn;
    private LocalDateTime returnOn;


    public RentalBoardGame(BoardGame boardGame, int rentalPrice) {
        this.boardGame = boardGame;
        this.rentalPrice = rentalPrice;
    }

    public BoardGame getBoardGame() {
        return boardGame;
    }

    public int getProductNumber() {
        return boardGame.getProductNumber();
    }

    public Customer getRentedBy() {
        return rentedBy;
    }

    public LocalDateTime getRentedOn() {
        return rentedOn;
    }

    public LocalDateTime getReturnOn() {
        return returnOn;
    }

    public String getFormattedRentedOn() {
        return returnOn == null
                ? "Ingen aktiv uthyrning"
                : returnOn.format(RETURN_DATE_FORMAT);
    }
    @Override
    public boolean rent(Customer customer) {
        if (customer == null || !isAvailable()) {
            return false;
        }
        rentedBy = customer;
        returnOn = LocalDateTime.now();
        returnOn = returnOn.plusDays(STANDARD_RENTAL_DAYS);
        return true;
    }
    @Override
    public boolean isAvailable() {
        return rentedBy == null;
    }
    @Override
    public boolean returnProduct() {
        if (!isAvailable()) {
            return false;
        }
        rentedBy = null;
        rentedOn = null;
        returnOn = null;
        return true;
    }
    public int returnDays() {
        if (returnOn == null) {
            return STANDARD_RENTAL_DAYS;
        }
        return (int) ChronoUnit.DAYS.between(LocalDateTime.now(), returnOn);
    }
    public int getOverdueFee() {
        if (returnOn == null) {
            return 0;
        }
        long overdueDays = ChronoUnit.DAYS.between(returnOn, LocalDateTime.now());
        return overdueDays > 0 ? (int) overdueDays * 10 : 0;
    }
    public int getRentalPrice() {
        return rentalPrice;
    }
    public String getTitle() {
        return boardGame.getTitle();
    }
}
