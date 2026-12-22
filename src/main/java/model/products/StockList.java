package model.products;

import java.util.HashMap;
import java.util.Map;

public class StockList {
    private final Map<Integer, BoardGame> boardGames = new HashMap<>();
    private final Map<Integer, DigitalGame> digitalGames = new HashMap<>();
    private final Map<Integer, RentalBoardGame> rentalBoardGames = new HashMap<>();
}
