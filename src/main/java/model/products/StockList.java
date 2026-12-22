package model.products;

import java.util.HashMap;
import java.util.Map;

public class StockList {
    private final Map<Integer, BoardGame> boardGames = new HashMap<>();
    private final Map<Integer, DigitalGame> digitalGames = new HashMap<>();
    private final Map<Integer, RentalBoardGame> rentalBoardGames = new HashMap<>();

    public void addBoardGame(BoardGame boardGame) {
        boardGames.put(boardGame.getProductNumber(), boardGame);
    }
    public void addDigitalGame(DigitalGame digitalGame) {
        digitalGames.put(digitalGame.getProductNumber(), digitalGame);
    }
    public void addRentalBoardGame(RentalBoardGame rentalBoardGame) {
        rentalBoardGames.put(rentalBoardGame.getProductNumber(), rentalBoardGame);
    }

    public Map<Integer, BoardGame> getBoardGames() {
        return boardGames;
    }

    public Map<Integer, DigitalGame> getDigitalGames() {
        return digitalGames;
    }

    public Map<Integer, RentalBoardGame> getRentalBoardGames() {
        return rentalBoardGames;
    }
}
