import java.util.ArrayList;
import java.util.Scanner;

class Food {

    String name;
    double price;

    public Food(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Customer {
    String name;
    String address;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
    }


    public void displayCustomer() {
        System.out.println("Customer Name: " + name);
        System.out.println("Address: " + address);
    }
}


public class FoodMenu {
    public static  void MenuandCustomer(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();
        System.out.println("Enter customer address: ");
        String customeAddress = sc.nextLine();

        Customer customer = new Customer(customerName, customeAddress);

        System.out.print("Enter the number of food items: ");
        int foodCount = sc.nextInt();
        sc.nextLine();

        ArrayList<Food> foodList = new ArrayList<>();

        for (int i = 0; i < foodCount; i++) {
            System.out.print("\nEnter food name: ");
            String foodName = sc.nextLine();
            System.out.print("Enter price: ");
            double price = sc.nextDouble();
            sc.nextLine();

            foodList.add(new Food(foodName, price));
        }

        System.out.println("\n--- Customer Details ---");
        customer.displayCustomer();

        displayFoodMenu(foodList);

        sc.close();
    }

    static void displayFoodMenu(ArrayList<Food> foodList) {
        System.out.println("\n--- Food Menu ---");
        for (Food food : foodList) {
            System.out.println(food.name + " - RS" + food.price);
        }
    }

    

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MenuandCustomer();
        scanner.close();

    }
}
