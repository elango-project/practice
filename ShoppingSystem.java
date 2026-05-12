import java.util.ArrayList;
import java.util.Scanner;
class User{
    int userid;
    String username;
    long phoneno;
    String address;
    User(int userid,String username,long phoneno,String address){
        this.userid=userid;
        this.username=username;
        this.phoneno=phoneno;
        this.address=address;
    }
}
class Product{
    int productid;
    String productname;
    int quantity;
    Product(int productid,String productname,int quantity){
        this.productid=productid;
        this.productname=productname;
        this.quantity=quantity;
    }
}
class Cart{
    int cartid;
    int productid;
    int userid;
    int quantity;
    Cart(int cartid,int productid,int userid,int quantity){
        this.cartid=cartid;
        this.productid=productid;
        this.userid=userid;
        this.quantity=quantity;
    }
}
class Order{
    int orderid;
    int productid;
    int userid;
    int deliveryid;
    Order(int orderid,int productid,int userid,int deliveryid){
        this.orderid=orderid;
        this.productid=productid;
        this.userid=userid;
        this.deliveryid=deliveryid;
    }
}
class Delivery{
    int deliveryid;
    String deliveryname;
    int orderid;
    int userid;
    String status;
    Delivery(int deliveryid,String deliveryname,int orderid,int userid,String status){
        this.deliveryid=deliveryid;
        this.deliveryname=deliveryname;
        this.orderid=orderid;
        this.userid=userid;
        this.status=status;
    }
}
class Review{
    int reviewid;
    int productid;
    int userid;
    String abtproduct;
    Review(int reviewid,int productid,int userid,String abtproduct){
        this.reviewid=reviewid;
        this.productid=productid;
        this.userid=userid;
        this.abtproduct=abtproduct;
    }
}
public class ShoppingSystem{
    static ArrayList<User> users=new ArrayList<>();
    static ArrayList<Product> products=new ArrayList<>();
    static ArrayList<Cart> carts=new ArrayList<>();
    static ArrayList<Order> orders=new ArrayList<>();
    static ArrayList<Delivery> deliveries=new ArrayList<>();
    static ArrayList<Review> reviews=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);
    public static void addUser(){
        System.out.print("Enter User Id: ");
        int uid=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Username: ");
        String uname=sc.nextLine();
        System.out.print("Enter Phone Number: ");
        long phone=sc.nextLong();
        sc.nextLine();
        System.out.print("Enter Address: ");
        String address=sc.nextLine();
        users.add(new User(uid,uname,phone,address));
        System.out.println("User Added Successfully");
    }
    public static void addProduct(){
        System.out.print("Enter Product Id: ");
        int pid=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Product Name: ");
        String pname=sc.nextLine();
        System.out.print("Enter Quantity: ");
        int qty=sc.nextInt();
        products.add(new Product(pid,pname,qty));
        System.out.println("Product Added Successfully");
    }
    public static void addCart(){
        System.out.print("Enter Cart Id: ");
        int cid=sc.nextInt();
        System.out.print("Enter Product Id: ");
        int pid=sc.nextInt();
        System.out.print("Enter User Id: ");
        int uid=sc.nextInt();
        System.out.print("Enter Quantity: ");
        int qty=sc.nextInt();
        carts.add(new Cart(cid,pid,uid,qty));
        System.out.println("Cart Added Successfully");
    }
    public static void placeOrder(){
        System.out.print("Enter Order Id: ");
        int oid=sc.nextInt();
        System.out.print("Enter Product Id: ");
        int pid=sc.nextInt();
        System.out.print("Enter User Id: ");
        int uid=sc.nextInt();
        System.out.print("Enter Delivery Id: ");
        int did=sc.nextInt();
        orders.add(new Order(oid,pid,uid,did));
        System.out.println("Order Placed Successfully");
    }
    public static void addDelivery(){
        System.out.print("Enter Delivery Id: ");
        int did=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Delivery Name: ");
        String dname=sc.nextLine();
        System.out.print("Enter Order Id: ");
        int oid=sc.nextInt();
        System.out.print("Enter User Id: ");
        int uid=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Status: ");
        String status=sc.nextLine();
        deliveries.add(new Delivery(did,dname,oid,uid,status));
        System.out.println("Delivery Added Successfully");
    }
    public static void addReview(){
        System.out.print("Enter Review Id: ");
        int rid=sc.nextInt();
        System.out.print("Enter Product Id: ");
        int pid=sc.nextInt();
        System.out.print("Enter User Id: ");
        int uid=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Review: ");
        String review=sc.nextLine();
        reviews.add(new Review(rid,pid,uid,review));
        System.out.println("Review Added Successfully");
    }
    public static void displayUsers(){
        for(User u:users){
            System.out.println(u.userid+" "+u.username+" "+u.phoneno+" "+u.address);
        }
    }
    public static void displayProducts(){
        for(Product p:products){
            System.out.println(p.productid+" "+p.productname+" "+p.quantity);
        }
    }
    public static void searchProduct(){
        System.out.print("Enter Product Id To Search: ");
        int id=sc.nextInt();
        for(Product p:products){
            if(p.productid==id){
                System.out.println("Product Found");
                System.out.println(p.productid+" "+p.productname+" "+p.quantity);
                return;
            }
        }
        System.out.println("Product Not Found");
    }
    public static void main(String[] args){
        while(true){
            System.out.println("1. Add User");
            System.out.println("2. Add Product");
            System.out.println("3. Add Cart");
            System.out.println("4. Place Order");
            System.out.println("5. Add Delivery");
            System.out.println("6. Add Review");
            System.out.println("7. Display Users");
            System.out.println("8. Display Products");
            System.out.println("9. Search Product");
            System.out.println("10. Exit");
            System.out.print("Enter Your Choice: ");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    addUser();
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    addCart();
                    break;
                case 4:
                    placeOrder();
                    break;
                case 5:
                    addDelivery();
                    break;
                case 6:
                    addReview();
                    break;
                case 7:
                    displayUsers();
                    break;
                case 8:
                    displayProducts();
                    break;
                case 9:
                    searchProduct();
                    break;
                case 10:
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}