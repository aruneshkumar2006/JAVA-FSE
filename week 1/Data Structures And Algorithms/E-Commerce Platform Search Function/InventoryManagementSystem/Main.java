import java.util.*;
class Product{
    private int productId;
    private String productName;
    private int quantity;
    private double price;
    public Product(int productId, String productName, int quantity, double price){
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }
    public int getProductId(){
        return productId;
    }
    public String getProductName(){
        return productName;
    }
    public int getQuantity(){
        return quantity;
    }
    public double getPrice(){
        return price;
    }
    public void setProductId(int productId){
        this.productId = productId;
    }
    public void setProductName(String productName){
        this.productName = productName;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    public void setPrice(double price){
        this.price = price;
    }
    @Override
    public String toString(){
        return "Product ID: " + productId + ", Product Name: " + productName + ", Quantity: " + quantity + ", Price: " + price;
    }
}
class InventoryManager{
    private HashMap<Integer, Product> inventory = new HashMap<>();

    public void addProduct(Product product){
        inventory.put(product.getProductId(), product);
        System.out.println("Product Added Successfully.....");
    }

    public void updateProduct(int productId, int quantity, int price){
        Product product = inventory.get(productId);
        if(product != null){
            product.setQuantity(quantity);
            product.setPrice(price);
            System.out.println("Product updated Successfully....");
        }
        else{
            System.out.println("Product not found");
        }
    }

    public void deleteProduct(int productId){
        if(inventory.remove(productId) != null){
            System.out.println("Product Deleted Successfully.....");
        }
        else{
            System.out.println("Product not found....");
        }
    }

    public void displayProduct(){
        for(Product product : inventory.values()){
            System.out.println(product);
        }
    }
}
public class Main{
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();

        manager.addProduct(new Product(1,"fan",50,5000));
        manager.addProduct(new Product(2,"AC",50,20000));
        manager.displayProduct();

        System.out.println("After updating....");
        manager.updateProduct(2,60,30000);
        manager.displayProduct();

        System.err.println("After Deleting...");
        manager.deleteProduct(2);
        manager.displayProduct();;
    }
}
