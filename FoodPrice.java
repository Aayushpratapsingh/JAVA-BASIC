import java.util.ArrayList;
import java.util.Scanner;

class Food {
    private int price;
    private String name;

    Food(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " - Rs. " + price;
    }
}

class Menu {
    private ArrayList<Food> foodList;

    public Menu() {
        this.foodList = new ArrayList<>();
    }

    public void addFood(Food food) {
        this.foodList.add(food);
    }

    public void displayMenu() {
        System.out.println("\n----- MENU LIST -----");
        for (Food food : foodList) {
            System.out.println(food);
        }
    }

    public boolean removeFood(String name) {
        for (Food food : foodList) {
            if (food.getName().equalsIgnoreCase(name)) {
                foodList.remove(food);
                return true;
            }
        }
        return false;
    }

    public int findPrice(String name) {
        for (Food food : foodList) {
            if (food.getName().equalsIgnoreCase(name)) {
                return food.getPrice();
            }
        }
        return -1;
    }
}

public class FoodPrice {
    public static void main(String[] args) {

        // diplay food name and price line by line from user
        // Scanner scanner = new Scanner(System.in);
        // ArrayList<Food> foodList = new ArrayList<>();

        // System.out.println("Enter food items:");

        // while (true) {
        // System.out.print("Food name: ");
        // String name = scanner.nextLine();
        // if (name.equalsIgnoreCase("done")) break;

        // System.out.print("Price: ");
        // int price = scanner.nextInt();
        // scanner.nextLine();

        // foodList.add(new Food(name, price));
        // }

        // System.out.println("\n----- FOOD LIST -----");
        // foodList.forEach(System.out::println);

        // scanner.close();
        // }
        // }

        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();

        menu.addFood(new Food("Momo", 200));
        menu.addFood(new Food("Pasta", 450));
        menu.addFood(new Food("Pizza", 500));
        menu.addFood(new Food("Burger", 300));

        menu.displayMenu();

        System.out.print("\nEnter the name of the item to remove: ");
        String itemToRemove = scanner.nextLine();
        if (menu.removeFood(itemToRemove)) {
            System.out.println(itemToRemove + " has been removed from the menu.");
        } else {
            System.out.println(itemToRemove + " is not found in the menu.");
        }

        menu.displayMenu();

        System.out.print("\nEnter the name of the item to find its price: ");
        String itemToFind = scanner.nextLine();
        int price = menu.findPrice(itemToFind);
        if (price != -1) {
            System.out.println("The price of " + itemToFind + " is Rs. " + price);
        } else {
            System.out.println(itemToFind + " is not found in the menu.");
        }

        scanner.close();
    }
}
