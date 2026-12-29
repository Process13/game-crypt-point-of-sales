package model.products;

public class BoardGame extends Game implements Buyable{
    private final byte minPlayers;
    private final byte maxPlayers;

    public BoardGame(String title, int price, int productNumber, int stock, byte minPlayers, byte maxPlayers) {
        super(title, price, productNumber, stock);
        this.minPlayers = minPlayers;
        this.maxPlayers = maxPlayers;
    }

    public byte getMinPlayers() {
        return minPlayers;
    }

    public byte getMaxPlayers() {
        return maxPlayers;
    }
    @Override
    public String getDetails() {
        return getTitle() + " Amount of players: (" + minPlayers + " - " +  maxPlayers + ")";
    }
    @Override
    public boolean buy() {
        return reduceStock(1);
    }
}
