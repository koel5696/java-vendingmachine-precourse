package vendingmachine.domain;

import java.util.ArrayList;
import java.util.List;

public enum Coin {
    COIN_500(500, 0),
    COIN_100(100, 0),
    COIN_50(50, 0),
    COIN_10(10, 0);

    private final int amount;
    private int count;

    Coin(final int amount, int count) {
        this.amount = amount;
        this.count = count;
    }

    public static List<Integer> createCoinList() {
        List<Integer> coins = new ArrayList<>();
        for(Coin coin : Coin.values()) {
            coins.add(coin.amount);
        }
        return coins;
    }

    public static void add(int randomCoin) {
        for(Coin coin : Coin.values()) {
            if(coin.amount == randomCoin) {
                coin.count++;
            }
        }
    }

    public static List<Coin> createCoins() {
        return List.of(Coin.values());
    }

    public static List<Integer> resultChange(int insertAmount) {
        List<Integer> result = new ArrayList<>();
        int bufferInsertAmount = insertAmount;

        for(Coin coin : Coin.values()) {
            if(coin.count > 0 && insertAmount > coin.count) { // 해당 잔돈이 존재하고 투입금액이 그 동전보다 커야함.
                if(bufferInsertAmount / coin.amount > coin.count) {
                    result.add(coin.count);
                    bufferInsertAmount -= coin.amount * coin.count;
                } else {
                    result.add(bufferInsertAmount / coin.amount);
                    bufferInsertAmount %= coin.amount;
                }
            } else
                result.add(0);
        }
        return result;
    }

    public int getAmount() {
        return amount;
    }

    public int getCount() {
        return count;
    }
}
