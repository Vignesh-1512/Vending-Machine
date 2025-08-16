package State;

import Entity.VendingMachine;
import Enums.Currency;

public class ItemSelectedState extends VendingMachineState{
    public ItemSelectedState(VendingMachine machine) {
        super(machine);
    }

    @Override
    public void insertCoin(Currency coin) {
        machine.addBalance(coin.getValue());
        int price=machine.getSelectedItem().getPrice();
        if(price>=machine.getBalance()){
            machine.setCurrentState(new HasMoneyState(machine));
            System.out.println("Sufficient amount received");
        }
        System.out.println("Insufficeint amount for "+machine.getSelectedItem());
    }

    @Override
    public void selectItem(int code) {

    }

    @Override
    public void dispense() {

    }

    @Override
    public void refund() {

    }
}
