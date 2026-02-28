package LogisticSystem;

public class DeliveryData {

    public String delivery_id;
    public String delivery_name;
    public String delivery_contact;
    public String delivery_address;
    public String delivery_location;

    DeliveryData(String id, String name, String address, String contact, String srcLocation){
        this.delivery_id = id;
        this.delivery_name = name;
        this.delivery_address = address;
        this.delivery_contact = contact;
        this.delivery_location = srcLocation;
    }
}
