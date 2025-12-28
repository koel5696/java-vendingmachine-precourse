package vendingmachine.view;

import java.util.List;
import vendingmachine.domain.Coin;

public class OutputView {

    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void printChange(List<Coin> coins) {
        System.out.println();
        System.out.println("자판기가 보유한 동전");
        for(Coin coin : coins) {
            System.out.println(coin.getAmount() + "원 - " + coin.getCount() + "개");
        }
    }

    public void printResult(List<Integer> result, int insertAmount) {
        System.out.println();
        System.out.println("투입 금액: " + insertAmount + "원");
        System.out.println("잔돈");

        Coin[] coins = Coin.values();
        for (int i = 0; i < coins.length; i++) {
            int count = result.get(i);
            if (count == 0) {
                continue;
            }
            System.out.println(coins[i].getAmount() + "원 - " + count + "개");
        }

    }
}
