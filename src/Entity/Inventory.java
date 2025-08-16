package Entity;

import java.util.*;

public class Inventory {
    private final Map<Integer, Item> itemMap = new HashMap<>();
    private final Map<Integer, Integer> stockMap = new HashMap<>();

    public void addItem(int code,Item item,int quantity){
        itemMap.put(code,item);
        stockMap.put(code,quantity);
    }

    public void reduceStock(int code){
        stockMap.put(code,stockMap.getOrDefault(code,0)-1);
    }

    public Item getItem(int code){
        return itemMap.get(code);
    }

    public boolean isAvailable(int code){
        return stockMap.get(code)>0;
    }


}
