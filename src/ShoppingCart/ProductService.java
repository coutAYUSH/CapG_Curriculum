package ShoppingCart;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class ProductService {

    public List<ProductData> plist = new ArrayList<>();

    public void addProduct(String name,String detail, String customer){
        if(name.length() == 0 || customer.length() == 0){
            System.out.println("Incomplete details");
            return;
        }

        plist.add(new ProductData(name,detail,customer));


    }

    public List<ProductData> showList() {
        return plist;
    }


    public List<ProductData> getByCustomer(String name){

        List<ProductData> ans = new ArrayList<>();
        for(ProductData i : plist){
            if(i.ownedBy.equals(name)){
               ans.add(i);

            }
        }

        return ans;
    }
}
