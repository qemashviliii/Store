package org.example;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class database {
    private static final Map<String,Item> data= new HashMap<>();

    public static Collection<Item> getAll(){
        return data.values();
    }
    public static Item getOne(String ID){
        return data.get(ID);
    }
    public static Item add(Item item){
         data.put(item.getId(),item);
        return item;
    }
    public static Item update(String id, Integer price, Integer quantity) {
        Item item = database.getOne(id);
        if (item != null) {
            if (price != null) item.setPrice(price);
            if (quantity != null) item.setQuantity(quantity);
        }
        return item;
    }
    public static void delete(String id){
        data.remove(id);
    }

}
