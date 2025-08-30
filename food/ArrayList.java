package food;

class Food{
    String name;
    int price;

    public Food(){
        name = "default";
        price = 0;
    }

    public Food(String name, int price){
        this.name = name;
        this.price = price;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
}
public class ArrayList{
    public static void main (String[] args){}
}