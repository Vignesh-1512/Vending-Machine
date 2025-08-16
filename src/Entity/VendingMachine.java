package Entity;

import Enums.Currency;
import State.IdleState;
import State.ItemSelectedState;
import State.VendingMachineState;

public class VendingMachine {
    private Inventory inventory=new Inventory();
    private int balance=0;
    private VendingMachineState currentState;
    private int selectedItem;

    public VendingMachine() {
        currentState = new IdleState(this);
    }



    public Inventory getInventory() {
        return inventory;
    }

    public Item getSelectedItem() {
        return inventory.getItem(selectedItem);
    }

    public void setSelectedItem(int selectedItem) {
        this.selectedItem = selectedItem;
    }

    public void setCurrentState(VendingMachineState currentState) {
        this.currentState = currentState;
    }

    public void addBalance(int coin){
        balance+=coin;
    }

    public int getBalance(){
        return this.balance;
    }

    public void dispense(){
        Item item=inventory.getItem(selectedItem);
        if(balance>item.getPrice()){
            inventory.reduceStock(selectedItem);
            int change=balance-item.getPrice();
            System.out.println("take your change" +change);
        }
        else{
            refundbalance();
        }
        reset();
        setCurrentState(new IdleState(this));
    }

    public void reset(){
        balance=0;
    }

    public void refundbalance(){
        System.out.println("Refunding balance");
        balance=0;
    }

    public Item addItem(int id, String name, int price,int quantity){
        Item item=new Item(id,name,price);
        inventory.addItem(id,item,quantity);
        return item;
    }

    public void selectItem(int id){
        currentState.selectItem(id);
    }

    public void insertCoin(Currency coin){
        currentState.insertCoin(coin);
    }
}
