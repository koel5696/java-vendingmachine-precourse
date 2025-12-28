package vendingmachine.domain;

public class InsertAmount {
    private int amount;

    public InsertAmount(String amount) {
        this.amount = Integer.parseInt(amount);
    }

    public void decrease(int price) {
        if(amount - price < 0) {
            throw new IllegalArgumentException("[ERROR] 현재 투입 금액으로 살 수 없는 상품입니다.");
        }
        amount -= price;
    }

    public int getAmount() {
        return amount;
    }

    public boolean amountIsShortFall(Products products) {
        return products.compareMinPrice(amount);
    }
}
