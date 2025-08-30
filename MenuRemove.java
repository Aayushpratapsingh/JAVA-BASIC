import java.util.ArrayList;

class Food {

    private int price;
    private String name;

    Food(String name, int price) {
        this.setPrice(price);
        this.setName(name);
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " - " + price;
    }
}

class Menu {

    private ArrayList<Food> foodList;
    private int totalPrice;

    public Menu() {
        this.foodList = new ArrayList<>();
        this.totalPrice = 0;
    }

    public void addFood(Food food) {
        this.foodList.add(food);
        this.totalPrice += food.getPrice();
    }

    public void removeFood(String name) {
        foodList.removeIf(food -> food.getName().equals(name) && (totalPrice -= food.getPrice()) == totalPrice);
    }
    

    public int getTotalPrice() {
        return totalPrice;
    }

   
    public String toString() {
        return "Menu: " + foodList.toString() + "\nTotal Price: " + totalPrice;
    }
}

public class MenuRemove{

    public static void main(String[] args) {

        Menu menu = new Menu();
        menu.addFood(new Food("Momo", 200));
        menu.addFood(new Food("Pasta", 450));
        menu.addFood(new Food("Pizza", 500));
        menu.addFood(new Food("Burger", 300));
        System.out.println(menu);

    
    }
}








// food food = new food();
// food.setName("Pizza");
// food.setPrice(564);
// System.out.println(food.getname());
// System.out.println(food.getprice());

// int num = 5;
// String a = String.valueOf(num);
// System.out.println(a);
// String b = "6";
// int c = Integer.parseInt(b);
// System.out.println(c);

// ArrayList<String> cars = new ArrayList<String>();
// cars.add("Volvo");
// cars.add("BMW");
// cars.add("Ford");
// System.out.println(cars);

// ArrayList List = new ArrayList<>();
// Example ex = new Example();

// List.add("Hello");
// List.add("World");
// List.add(ex);
// boolean isContains = List.contains(ex);
// System.out.println("Does ex object exists in list: "+isContains);
// System.out.println(List);
// List.remove(ex);







