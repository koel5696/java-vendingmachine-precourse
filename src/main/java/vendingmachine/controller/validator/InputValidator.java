package vendingmachine.controller.validator;

import java.math.BigInteger;
import java.util.List;

public class InputValidator {
    private static final String AMOUNT_REGEX = "[0-9]+";
    private static final String PRODUCT_REGEX = "^\\[.+\\]$";

    private InputValidator() {}

    public static void validateAmount(String inputAmount) {
        if(!inputAmount.matches(AMOUNT_REGEX)) {
            throw new IllegalArgumentException("[ERROR] 양수로 입력하세요.");
        }

        if(inputAmount.length() > 1 && inputAmount.startsWith("0")) {
            throw new IllegalArgumentException("[ERROR] 숫자는 0으로 시작할 수 없습니다.");
        }

        validateOverflow(inputAmount);
    }

    private static void validateOverflow(String inputAmount) {
        BigInteger Amount = new BigInteger(inputAmount);
        BigInteger maxInt = BigInteger.valueOf(Integer.MAX_VALUE);

        if(Amount.compareTo(maxInt) > 0) {
            throw new IllegalArgumentException("[ERROR] 너무 큰 숫자 입니다.");
        }
    }

    public static void validateProducts(String[] inputProducts) {
        for(String inputProduct : inputProducts) {
            if (!inputProduct.matches(PRODUCT_REGEX)) {
                throw new IllegalArgumentException("[ERROR] 상품은 ;를 구분자로 하여 [상품명,가격,갯수] 형태로 입력하세요.");
            }
        }
    }
}
