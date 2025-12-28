package vendingmachine.controller.util;

import java.util.ArrayList;
import java.util.List;

public class ProductSplit {

    private ProductSplit() {}

    public static List<String[]> splitProduct(List<String> inputProducts) {
        List<String[]> products = new ArrayList<>();

        for(String inputProduct : inputProducts) {
            String product = inputProduct.substring(1, inputProduct.length()-1);
            products.add(product.split(","));
        }

        return products;
    }
}
