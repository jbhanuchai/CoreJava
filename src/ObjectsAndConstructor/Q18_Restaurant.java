package ObjectsAndConstructor;
class Restaurant {
    String[] menuItems = new String[10];
    double[] prices = new double[10];
    double[] ratings = new double[10];
    int count;
    void addItem(String item, double price, double rating) {
        if (count < menuItems.length && price >= 0 && rating >= 0 && rating <= 5) {
            menuItems[count] = item;
            prices[count] = price;
            ratings[count] = rating;
            count++;
        } else System.out.println("Cannot add item.");
    }
    void removeItem(String item) {
        for (int i = 0; i < count; i++) {
            if (menuItems[i].equals(item)) {
                for (int j = i; j < count - 1; j++) {
                    menuItems[j] = menuItems[j + 1];
                    prices[j] = prices[j + 1];
                    ratings[j] = ratings[j + 1];
                }
                count--;
                menuItems[count] = null;
                prices[count] = 0;
                ratings[count] = 0;
                return;
            }
        }
        System.out.println("Item not found.");
    }
    double calculateAverageRating() {
        if (count == 0) return 0;
        double sum = 0;
        for (int i = 0; i < count; i++) sum += ratings[i];
        return sum / count;
    }
    void display() {
        for (int i = 0; i < count; i++) System.out.println(menuItems[i] + " Price: " + prices[i] + " Rating: " + ratings[i]);
        System.out.printf("Average rating: %.2f%n", calculateAverageRating());
    }
}
public class Q18_Restaurant {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();
        restaurant.addItem("Dosa", 8, 4.5);
        restaurant.addItem("Idli", 6, 4.0);
        restaurant.display();
        restaurant.removeItem("Idli");
        System.out.println("Updated menu:");
        restaurant.display();
    }
}
