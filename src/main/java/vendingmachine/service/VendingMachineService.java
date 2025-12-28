package vendingmachine.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import vendingmachine.domain.Coin;
import vendingmachine.domain.InsertAmount;
import vendingmachine.domain.Product;
import vendingmachine.domain.Products;
import vendingmachine.domain.VendingMachine;
import vendingmachine.domain.VendingMachineAmount;

public class VendingMachineService {

    public VendingMachine createVendingMachine(VendingMachineAmount vendingMachineAmount) {
        int amount = vendingMachineAmount.amount();
        List<Integer> numbers = Coin.createCoinList();

        while(amount != 0) {
            int randomCoin = Randoms.pickNumberInList(numbers);
            if(amount - randomCoin >= 0) {
                amount -= randomCoin;
                Coin.add(randomCoin);
            }
        }
        return new VendingMachine(Coin.createCoins());
    }

    public void buy(Products products, InsertAmount insertAmount, String productName) {
        Product product = products.isExist(productName); // 존재하면
        insertAmount.decrease(product.getPrice()); //투입 금액 감소
        product.decreaseQuantity(); //재고 감소
    }
}
