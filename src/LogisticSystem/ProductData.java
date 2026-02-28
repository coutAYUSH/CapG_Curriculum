package LogisticSystem;

public class ProductData {
    public String prod_id;
    public String prod_name;
    public int prod_quantity;
    public String prod_detail;

    ProductData(String id, String name, int quantity, String detail){
        this.prod_id = id;
        this.prod_name = name;
        this.prod_quantity = quantity;
        this.prod_detail = detail;
    }
}
