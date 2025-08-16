package State;

import Entity.VendingMachine;
import Enums.Currency;

public class DispenseState extends VendingMachineState{
    public DispenseState(VendingMachine machine) {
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

    }

    @Override
    public void refund() {

    }


}
