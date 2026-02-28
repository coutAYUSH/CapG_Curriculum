package ShoppingCart;

import java.util.List;
import java.util.Scanner;

public class UserService {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ProductService obj = new ProductService();

        while (true) {
            System.out.println("\nChoose an option: create | show | search | exit");
            String choice = sc.nextLine().toLowerCase();

            switch (choice) {

                case "create":
                    System.out.println("Enter product name:");
                    String prod = sc.nextLine();

                    System.out.println("Enter product detail:");
                    String detail = sc.nextLine();

                    System.out.println("Enter customer name:");
                    String customer = sc.nextLine();

                    obj.addProduct(prod, detail, customer);
                    System.out.println("Product detail created ");
                    break;

                case "show":
                    List<ProductData> temp = obj.showList();
                    temp.stream().forEach(p-> System.out.println("Product: "+p.name+ ", Detail: "+p.detail+ ", Customer: "+p.ownedBy));
                    break;

                case "search":
                    System.out.println("Enter customer name:");
                    String customerName = sc.nextLine();

                    List<ProductData> t2 = obj.getByCustomer(customerName);
                    t2.stream().forEach(p-> System.out.println("Product: "+p.name+ ", Detail: "+p.detail+ ", Customer: "+p.ownedBy));
                    break;

                case "exit":
                    System.out.println("Exiting... Bye 👋");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please type: create/show/search/exit");
            }
        }

    }
}
