package ObjectsAndConstructor;
class Product {
    String name;
    int quantity;
    Product(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }
}
class Inventory {
    Product[] products = new Product[10];
    int count;
    void addProduct(Product product) {
        if (count < products.length) products[count++] = product;
        else System.out.println("Inventory is full.");
    }
    void removeProduct(String name) {
        for (int i = 0; i < count; i++) {
            if (products[i].name.equals(name)) {
                for (int j = i; j < count - 1; j++) products[j] = products[j + 1];
                products[--count] = null;
                return;
            }
        }
        System.out.println("Product not found.");
    }
    void checkLowInventory(int threshold) {
        for (int i = 0; i < count; i++) {
            if (products[i].quantity < threshold) System.out.println("Low stock: " + products[i].name + " - " + products[i].quantity);
        }
    }
    void display() {
        for (int i = 0; i < count; i++) System.out.println(products[i].name + ": " + products[i].quantity);
    }
}
public class Q13_Inventory {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        inventory.addProduct(new Product("Laptop", 3));
        inventory.addProduct(new Product("Mouse", 20));
        inventory.display();
        inventory.checkLowInventory(5);
        inventory.removeProduct("Mouse");
        System.out.println("Updated inventory:");
        inventory.display();
    }
}
