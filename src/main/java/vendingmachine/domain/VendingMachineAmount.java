package vendingmachine.domain;

public record VendingMachineAmount(
        int amount
) {
    public VendingMachineAmount(String amount) {
        this(Integer.parseInt(amount));
        validAmount();
    }

    private void validAmount() {
        if(amount < 100 || amount % 10 != 0) {
            throw new IllegalArgumentException("[ERROR] 자판기 보유금액은 100원 이상이면서 10원으로 나눠떨어져야 합니다.");
        }
    }

}
