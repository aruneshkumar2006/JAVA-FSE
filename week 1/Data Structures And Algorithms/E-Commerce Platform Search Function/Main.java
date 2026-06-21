
class Product {
    private int productId;
    private String productName;
    private String category;

    public Product(int productId, String productName, String category) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "Product ID: " + productId + ", Name: " + productName + ", Category: " + category;
    }
}

class LinearSearch {

    public static Product search(Product[] products, String productName) {

        for (Product product : products) {
            if (product.getProductName().equalsIgnoreCase(productName)) {
                return product;
            }
        }

        return null;
    }
}

class BinarySearch {

    public static Product search(Product[] products, String productName) {

        int left = 0;
        int right = products.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            int comparison =
                    products[mid].getProductName().compareToIgnoreCase(productName);

            if (comparison == 0) {
                return products[mid];
            }
            else if (comparison < 0) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return null;
    }
}

public class Main {

    public static void main(String[] args) {

        Product[] products = {
            new Product(101, "Laptop", "Electronics"),
            new Product(102, "Mouse", "Accessories"),
            new Product(103, "Phone", "Electronics"),
            new Product(104, "Tablet", "Electronics"),
            new Product(105, "Watch", "Accessories")
        };

        Product result1 = LinearSearch.search(products, "Phone");

        System.out.println("Linear Search Result:");
        System.out.println(result1);

        Product[] sortedProducts = {
            new Product(101, "Laptop", "Electronics"),
            new Product(102, "Mouse", "Accessories"),
            new Product(103, "Phone", "Electronics"),
            new Product(104, "Tablet", "Electronics"),
            new Product(105, "Watch", "Accessories")
        };

        Product result2 = BinarySearch.search(sortedProducts, "Phone");

        System.out.println("Binary Search Result:");
        System.out.println(result2);
    }
}