package State;


import Entity.VendingMachine;
import Enums.Currency;

public abstract class VendingMachineState {
    VendingMachine machine;

    VendingMachineState(VendingMachine machine){
        this.machine=machine;
    }

    public abstract void insertCoin(Currency coin);
    public abstract void selectItem(int code);
    public abstract void dispense();
    public abstract void refund();
}
