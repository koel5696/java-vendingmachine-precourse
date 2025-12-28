package vendingmachine.controller;

import java.util.List;
import vendingmachine.controller.validator.InputValidator;
import vendingmachine.domain.Coin;
import vendingmachine.domain.InsertAmount;
import vendingmachine.domain.Products;
import vendingmachine.domain.VendingMachine;
import vendingmachine.domain.VendingMachineAmount;
import vendingmachine.service.VendingMachineService;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

public class VendingMachineController {
    private final InputView inputView;
    private final OutputView outputView;
    private final VendingMachineService vendingMachineService;

    public VendingMachineController(InputView inputView, OutputView outputView,
                                    VendingMachineService vendingMachineService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.vendingMachineService = vendingMachineService;
    }

    public void run() {
        VendingMachineAmount vendingMachineAmount = haveAmount();
        VendingMachine vendingMachine = vendingMachineService.createVendingMachine(vendingMachineAmount);
        outputView.printChange(vendingMachine.getCoins());
        Products products = products();
        InsertAmount insertAmount = insertAmount();
        outputView.printResult(buyProduct(products, insertAmount), insertAmount.getAmount());
    }

    private VendingMachineAmount haveAmount() {
        while(true) {
            try {
                String inputMachineAmount = inputView.inputHaveAmount();
                InputValidator.validateAmount(inputMachineAmount);
                return new VendingMachineAmount(inputMachineAmount);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private Products products() {
        while(true) {
            try {
                String[] inputProducts = inputView.inputProducts().split(";");
                InputValidator.validateProducts(inputProducts);
                return new Products(inputProducts);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private InsertAmount insertAmount() {
        while(true) {
            try {
                String inputInsertAmount = inputView.inputInsertAmount();
                InputValidator.validateAmount(inputInsertAmount);
                return new InsertAmount(inputInsertAmount);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private List<Integer> buyProduct(Products products, InsertAmount insertAmount) {
        while(true) {
            try {
                if(insertAmount.amountIsShortFall(products) || products.isAllSoldOut()) {
                    return Coin.resultChange(insertAmount.getAmount());
                }
                String inputProductName = inputView.inputBuyProduct(insertAmount.getAmount());
                vendingMachineService.buy(products, insertAmount, inputProductName);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
