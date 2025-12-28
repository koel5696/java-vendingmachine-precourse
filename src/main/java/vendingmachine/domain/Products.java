package vendingmachine.domain;

import java.util.Arrays;
import java.util.List;

public class Products {
    private final List<Product> products;
    private final int minPrice;

    public Products(String[] inputProducts) {
        this.products = Arrays.stream(inputProducts)
                .map(Product::from)
                .toList();
        this.minPrice = createMinPrice();

    }

    private int createMinPrice() {
        int min = Integer.MAX_VALUE;
        for(Product product : products) {
            min = product.comparePrice(min);
        }
        return min;
    }

    public Product isExist(String productName) {
        for(Product product : products) {
            if(product.compareName(productName)) {
                return product;
            }
        }
        throw new IllegalArgumentException("[ERROR] 존재하지 않는 상품입니다.");
    }

    public boolean compareMinPrice(int insertAmount) {
        return minPrice > insertAmount;
    }

    public boolean isAllSoldOut() {
        for(Product product : products) {
            if(!product.isSoldOut()) { //재고가 하나라도 있으면 ㄱㅊ
                return false;
            }
        }
        return true; //모두 순회하고도 전부 매진이면 끝.
    }
}
