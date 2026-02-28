package FoodDeliverySystem;



import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


class ItemPair{
    private double price;
    private String itemName;

    ItemPair(String itemName, double price){
        this.itemName = itemName;
        this.price = price;
    }
}

public class MenuItem {

    private static Set<ItemPair> menu;

    MenuItem(){
        menu = new HashSet<>();
    }

    public void addItem(String name, double price){
        ItemPair item = new ItemPair(name, price);
        if(menu.contains(item)){
            System.out.println("Item already exists ");
            return;
        }
        menu.add(item);
        System.out.println("Item added");
    }

    public void deleteItem(String name, double price){

        ItemPair item = new ItemPair(name, price);
       if(!menu.contains(item)){
           System.out.println("Item does not exist ");
           return;
       }

       menu.remove(item);
    }
}
