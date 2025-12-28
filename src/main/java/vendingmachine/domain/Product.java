package vendingmachine.domain;

import vendingmachine.controller.validator.InputValidator;

public class Product {
    private final String name;
    private int price;
    private int quantity;

    public Product(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public static Product from(String inputProduct) {
        String[] product = inputProduct.substring(1, inputProduct.length()-1).split(",");

        String name = product[0];
        InputValidator.validateAmount(product[1]);
        int price = Integer.parseInt(product[1]);

        InputValidator.validateAmount(product[2]);
        int quantity = Integer.parseInt(product[2]);
        return new Product(name, price, quantity);
    }

    public boolean compareName(String productName) {
        return name.equals(productName);
    }

    public int comparePrice(int min) {
        return Math.min(min, price);
    }

    public boolean isSoldOut() {
        return quantity == 0;
    }

    public void decreaseQuantity() {
        quantity--;
    }

    public int getPrice() {
        return price;
    }
}
