package State;

import Entity.VendingMachine;
import Enums.Currency;

public class HasMoneyState extends VendingMachineState {
    public HasMoneyState(VendingMachine machine) {
        super(machine);
    }

    @Override
    public void insertCoin(Currency coin) {

    }

    @Override
    public void selectItem(int code) {

    }

    @Override
    public void dispense() {
        machine.setCurrentState(new DispenseState(machine));
        machine.dispense();
    }

    @Override
    public void refund() {
        machine.refundbalance();
        machine.reset();
        machine.setCurrentState(new IdleState(machine));
    }
}
