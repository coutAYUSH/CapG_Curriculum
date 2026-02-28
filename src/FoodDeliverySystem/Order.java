package FoodDeliverySystem;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Order {

    private static int index;
    private static Map<Integer, OrderDetail> orderMap;

    public Order(){
        orderMap = new HashMap<>();
        index = 0;
    }

    public void createOrder(String customer, String mobile, String address, String item, double price){
        DeliveryAgent obj = new DeliveryAgent();
       AgentDetail agentDetail = obj.assignAgent();
       if(agentDetail == null){
           System.out.println("No delivery partner available");
       }

    }


}
