import java.util.*;

class Product{

    String name;
    String category;

    int minPrice;
    int maxPrice;

    int basePrice;
    int price;
    int discount;

    int stock;
    int sold;

    int revenue;
    double rating;
    String demand;

    ArrayList<Integer> priceHistory=new ArrayList<>();

    Product(String name,String category,int min,int max){

        this.name=name;
        this.category=category;

        minPrice=min;
        maxPrice=max;

        basePrice=min+(int)(Math.random()*(max-min));

        discount=calculateDiscount();

        price=basePrice-(basePrice*discount/100);

        stock=(int)(Math.random()*200)+50;

        sold=(int)(Math.random()*stock);

        revenue=price*sold;

        rating=3+Math.random()*2;

        demand=calculateDemand();

        priceHistory.add(price);
    }

    int calculateDiscount(){

        int range=maxPrice-minPrice;

        if(range>5000) return 20;
        else if(range>2000) return 15;
        else if(range>1000) return 10;
        else return 5;
    }

    String calculateDemand(){

        if(sold>150) return "HIGH";
        else if(sold>80) return "MEDIUM";
        else return "LOW";
    }
}

class CartItem{

    Product product;
    int qty;

    CartItem(Product p){
        product=p;
        qty=1;
    }
}

public class Main{

    static Scanner sc=new Scanner(System.in);

    static String user=null;

    static ArrayList<Product> products=new ArrayList<>();
    static ArrayList<CartItem> cart=new ArrayList<>();
    static ArrayList<Product> wishlist=new ArrayList<>();

    static Queue<String> notifications=new LinkedList<>();

    static boolean voucher=false;

    static void login(){

        System.out.print("Enter Username: ");
        String u=sc.next();

        System.out.print("Enter Password: ");
        String p=sc.next();

        user=u;

        System.out.println("Login Successful. Welcome "+user);
    }

    static void addProduct(){

        System.out.print("Product Name: ");
        String name=sc.next();

        System.out.print("Category: ");
        String cat=sc.next();

        System.out.print("Min Price: ");
        int min=sc.nextInt();

        System.out.print("Max Price: ");
        int max=sc.nextInt();

        Product p=new Product(name,cat,min,max);

        products.add(p);

        notifications.add("Product Added: "+name);

        System.out.println("Product Generated Successfully");
    }

    static void viewProducts(){

        System.out.println("\nAvailable Products");

        for(int i=0;i<products.size();i++){

            Product p=products.get(i);

            System.out.println((i+1)+". "+p.name+" | Price:"+p.price);
        }
    }

    static void productInsights(){

        System.out.print("Enter product number: ");

        int id=sc.nextInt()-1;

        if(id<0 || id>=products.size()){
            System.out.println("Invalid product");
            return;
        }

        Product p=products.get(id);

        System.out.println("\nProduct: "+p.name);
        System.out.println("Category: "+p.category);
        System.out.println("Price: "+p.price);
        System.out.println("Rating: "+(int)p.rating);
        System.out.println("Stock: "+p.stock);
        System.out.println("Sold: "+p.sold);
        System.out.println("Revenue: "+p.revenue);
        System.out.println("Demand: "+p.demand);
    }

    static void addToCart(){

        System.out.print("Enter product number: ");

        int id=sc.nextInt()-1;

        if(id<0 || id>=products.size()){
            System.out.println("Invalid product");
            return;
        }

        Product p=products.get(id);

        for(CartItem c:cart){

            if(c.product==p){
                c.qty++;
                System.out.println("Added to cart");
                return;
            }
        }

        cart.add(new CartItem(p));

        if(cart.size()>=3 && !voucher){

            voucher=true;

            System.out.println("Voucher Unlocked (10% Discount)");
        }

        System.out.println("Added to cart");
    }

    static void viewCart(){

        int total=0;

        System.out.println("\nCart Items");

        for(CartItem c:cart){

            System.out.println(c.product.name+" Price:"+c.product.price+" Qty:"+c.qty);

            total+=c.product.price*c.qty;
        }

        if(voucher){

            total=total*90/100;

            System.out.println("Voucher Applied 10%");
        }

        System.out.println("Total Price: "+total);
    }

    static void addWishlist(){

        System.out.print("Enter product number: ");

        int id=sc.nextInt()-1;

        if(id<0 || id>=products.size()){
            System.out.println("Invalid product");
            return;
        }

        Product p=products.get(id);

        wishlist.add(p);

        System.out.println("Added to Wishlist");
    }

    static void viewWishlist(){

        System.out.println("\nWishlist");

        for(Product p:wishlist){

            System.out.println(p.name+" Price:"+p.price);
        }
    }

    static void simulatePricing(){

        for(Product p:products){

            int change=(int)(Math.random()*10);

            if(p.demand.equals("HIGH"))
                p.price+=change;

            else if(p.demand.equals("LOW"))
                p.price-=change;

            if(p.price<1) p.price=1;

            p.priceHistory.add(p.price);

            notifications.add("Price Updated: "+p.name);
        }

        System.out.println("Dynamic Pricing Simulation Completed");
    }

    static void priceHistory(){

        System.out.print("Enter product number: ");

        int id=sc.nextInt()-1;

        if(id<0 || id>=products.size()){
            System.out.println("Invalid product");
            return;
        }

        Product p=products.get(id);

        System.out.println("\nPrice History of "+p.name);

        for(int price:p.priceHistory){

            System.out.println(price);
        }
    }

    static void analytics(){

        int totalRevenue=0;

        for(Product p:products){

            totalRevenue+=p.revenue;
        }

        System.out.println("Total Products: "+products.size());
        System.out.println("Total Revenue: "+totalRevenue);
    }

    static void checkout(){

        int total=0;

        for(CartItem c:cart){

            total+=c.product.price*c.qty;
        }

        if(voucher)
            total=total*90/100;

        System.out.println("Payment Successful: "+total);

        cart.clear();
    }

    static void showNotifications(){

        System.out.println("\nNotifications");

        while(!notifications.isEmpty()){

            System.out.println(notifications.poll());
        }
    }

    public static void main(String[] args){

        login();

        while(true){

            System.out.println("\n=== Dynamic Pricing Simulation Tracking Dashboard ===");

            System.out.println("1 Add Product");
            System.out.println("2 View Products");
            System.out.println("3 Product Insights");
            System.out.println("4 Add To Cart");
            System.out.println("5 View Cart");
            System.out.println("6 Add Wishlist");
            System.out.println("7 View Wishlist");
            System.out.println("8 Simulate Dynamic Pricing");
            System.out.println("9 Analytics");
            System.out.println("10 Notifications");
            System.out.println("11 Product Price History");
            System.out.println("12 Checkout");
            System.out.println("13 Logout & Exit");

            int ch=sc.nextInt();

            switch(ch){

                case 1: addProduct(); break;
                case 2: viewProducts(); break;
                case 3: productInsights(); break;
                case 4: addToCart(); break;
                case 5: viewCart(); break;
                case 6: addWishlist(); break;
                case 7: viewWishlist(); break;
                case 8: simulatePricing(); break;
                case 9: analytics(); break;
                case 10: showNotifications(); break;
                case 11: priceHistory(); break;
                case 12: checkout(); break;
                case 13: System.exit(0);
                default: System.out.println("Invalid Choice");
            }
        }
    }
}