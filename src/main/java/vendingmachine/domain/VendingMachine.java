package vendingmachine.domain;

import java.util.List;

public class VendingMachine {
    private final List<Coin> coins;

    public VendingMachine(List<Coin> coins) {
        this.coins = coins;
    }

    public List<Coin> getCoins() {
        return List.copyOf(coins);
    }
}
