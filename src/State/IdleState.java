package State;

import Entity.VendingMachine;
import Enums.Currency;

public class IdleState extends VendingMachineState{
    public IdleState(VendingMachine machine) {
        super(machine);
    }


    @Override
    public void insertCoin(Currency coin) {
        System.out.println("First Select Item");
    }

    @Override
    public void selectItem(int code) {
        if (!machine.getInventory().isAvailable(code)){
            System.out.println("Item not available");
            return;
        }
        machine.setSelectedItem(code);
        machine.setCurrentState(new ItemSelectedState(machine));
        System.out.println("Item selected "+code);
    }

    @Override
    public void dispense() {
        System.out.println("Can't dispense before payment");
    }

    @Override
    public void refund() {
        System.out.println("Can't refund in idle state");
    }
}
