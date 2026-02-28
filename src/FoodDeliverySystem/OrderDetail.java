package FoodDeliverySystem;

import javax.swing.*;

public class OrderDetail {
    private DeliveryAgent deliveryAgent;
    private CustomerDetail customerDetail;
    private String orderedItem;
    private double price;

    public OrderDetail(DeliveryAgent deliveryAgent, CustomerDetail customerDetail, String orderedItem, double price){
        this.deliveryAgent = deliveryAgent;
        this.customerDetail = customerDetail;
        this.orderedItem = orderedItem;
        this.price = price;
    }
}
